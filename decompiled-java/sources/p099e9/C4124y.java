package p099e9;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import p268l9.AbstractC7487h;
import p301n4.AbstractC8602a;
import p324o4.C9088b;

/* JADX INFO: renamed from: e9.y */
/* JADX INFO: loaded from: classes.dex */
public final class C4124y implements AbstractC8602a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SignInHubActivity f17126a;

    public /* synthetic */ C4124y(SignInHubActivity signInHubActivity, C4123x c4123x) {
        this.f17126a = signInHubActivity;
    }

    @Override // p301n4.AbstractC8602a.a
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo20498a(C9088b c9088b, Object obj) {
        SignInHubActivity signInHubActivity = this.f17126a;
        signInHubActivity.setResult(signInHubActivity.f7968F, signInHubActivity.f7969G);
        this.f17126a.finish();
    }

    @Override // p301n4.AbstractC8602a.a
    /* JADX INFO: renamed from: b */
    public final C9088b mo20499b(int i10, Bundle bundle) {
        return new C4106g(this.f17126a, AbstractC7487h.m31225b());
    }

    @Override // p301n4.AbstractC8602a.a
    /* JADX INFO: renamed from: c */
    public final void mo20500c(C9088b c9088b) {
    }
}
