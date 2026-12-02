package p331ob;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: ob.x9 */
/* JADX INFO: loaded from: classes.dex */
public final class C9597x9 implements InterfaceC9287ef {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9566va f36146a;

    public C9597x9(C9566va c9566va) {
        Objects.requireNonNull(c9566va);
        this.f36146a = c9566va;
    }

    @Override // p331ob.InterfaceC9287ef
    /* JADX INFO: renamed from: a */
    public final void mo37716a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f36146a.m38280p("auto", "_err", bundle);
        } else {
            this.f36146a.m38294w("auto", "_err", bundle, str);
        }
    }
}
