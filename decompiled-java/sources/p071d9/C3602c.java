package p071d9;

import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import p268l9.InterfaceC7495p;

/* JADX INFO: renamed from: d9.c */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C3602c implements InterfaceC7495p {

    /* JADX INFO: renamed from: a */
    public final Status f15594a;

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount f15595b;

    /* JADX INFO: renamed from: a */
    public GoogleSignInAccount m19105a() {
        return this.f15595b;
    }

    @Override // p268l9.InterfaceC7495p
    @NonNull
    /* JADX INFO: renamed from: n */
    public Status mo9750n() {
        return this.f15594a;
    }
}
