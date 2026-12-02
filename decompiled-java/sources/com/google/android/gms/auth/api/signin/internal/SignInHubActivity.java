package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import p099e9.C4115p;
import p099e9.C4124y;
import p121f4.ActivityC4929v;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public class SignInHubActivity extends ActivityC4929v {

    /* JADX INFO: renamed from: H */
    public static boolean f7964H = false;

    /* JADX INFO: renamed from: C */
    public boolean f7965C = false;

    /* JADX INFO: renamed from: D */
    public SignInConfiguration f7966D;

    /* JADX INFO: renamed from: E */
    public boolean f7967E;

    /* JADX INFO: renamed from: F */
    public int f7968F;

    /* JADX INFO: renamed from: G */
    public Intent f7969G;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f7965C) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.m9733A3() != null) {
                GoogleSignInAccount googleSignInAccountM9733A3 = signInAccount.m9733A3();
                if (googleSignInAccountM9733A3 == null) {
                    Log.e("AuthSignInClient", "Google account is null");
                    m9739v1(12500);
                    return;
                }
                C4115p.m20488a(this).m20491c(this.f7966D.m9735A3(), googleSignInAccountM9733A3);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountM9733A3);
                this.f7967E = true;
                this.f7968F = i11;
                this.f7969G = intent;
                m9738u1();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m9739v1(intExtra);
                return;
            }
        }
        m9739v1(8);
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            m9739v1(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            m9739v1(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f7966D = signInConfiguration;
        if (bundle == null) {
            if (f7964H) {
                setResult(0);
                m9739v1(12502);
                return;
            } else {
                f7964H = true;
                m9740w1(action);
                return;
            }
        }
        boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
        this.f7967E = z10;
        if (z10) {
            this.f7968F = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            if (intent2 != null) {
                this.f7969G = intent2;
                m9738u1();
            } else {
                Log.e("AuthSignInClient", "Sign in result data cannot be null");
                setResult(0);
                finish();
            }
        }
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f7964H = false;
    }

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f7967E);
        if (this.f7967E) {
            bundle.putInt("signInResultCode", this.f7968F);
            bundle.putParcelable("signInResultData", this.f7969G);
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m9738u1() {
        m23625m1().mo35421c(0, null, new C4124y(this, null));
        f7964H = false;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m9739v1(int i10) {
        Status status = new Status(i10);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f7964H = false;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m9740w1(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.f7966D);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f7965C = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            m9739v1(17);
        }
    }
}
