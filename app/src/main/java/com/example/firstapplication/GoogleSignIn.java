package com.example.firstapplication;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

import java.util.Locale;
import java.util.concurrent.Executor;

final class GoogleSignIn {
    private GoogleSignIn() {
    }

    static void start(final Activity activity) {
        GetSignInWithGoogleOption option = new GetSignInWithGoogleOption.Builder(
                activity.getString(R.string.default_web_client_id)
        ).build();
        GetCredentialRequest request = new GetCredentialRequest.Builder()
                .addCredentialOption(option)
                .build();
        Executor executor = ContextCompat.getMainExecutor(activity);
        CredentialManager.create(activity).getCredentialAsync(
                activity,
                request,
                null,
                executor,
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(GetCredentialResponse result) {
                        signInToFirebase(activity, result.getCredential());
                    }

                    @Override
                    public void onError(GetCredentialException error) {
                        if (isCancellation(error) || !isAlive(activity)) {
                            return;
                        }
                        Toast.makeText(activity, R.string.google_sign_in_failed, Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    private static void signInToFirebase(final Activity activity, Credential credential) {
        if (!isAlive(activity)) {
            return;
        }
        if (!(credential instanceof CustomCredential)
                || !GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(credential.getType())) {
            Toast.makeText(activity, R.string.google_sign_in_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        final String idToken;
        try {
            idToken = GoogleIdTokenCredential.createFrom(credential.getData()).getIdToken();
        } catch (Exception error) {
            Toast.makeText(activity, R.string.google_sign_in_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        AuthCredential firebaseCredential = GoogleAuthProvider.getCredential(idToken, null);
        FirebaseAuth.getInstance().signInWithCredential(firebaseCredential)
                .addOnCompleteListener(activity, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(Task<AuthResult> task) {
                        if (!isAlive(activity)) {
                            return;
                        }
                        if (!task.isSuccessful()) {
                            Toast.makeText(activity, R.string.google_sign_in_failed, Toast.LENGTH_SHORT).show();
                            return;
                        }
                        Intent home = new Intent(activity, HomeActivity.class);
                        home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        activity.startActivity(home);
                    }
                });
    }

    private static boolean isCancellation(GetCredentialException error) {
        if (error instanceof GetCredentialCancellationException) {
            return true;
        }
        String type = error.getType();
        if (type != null && type.toUpperCase(Locale.US).contains("CANCEL")) {
            return true;
        }
        String message = error.getMessage();
        return message != null && message.toLowerCase(Locale.US).contains("cancel");
    }

    private static boolean isAlive(Activity activity) {
        return !activity.isFinishing() && !activity.isDestroyed();
    }
}
