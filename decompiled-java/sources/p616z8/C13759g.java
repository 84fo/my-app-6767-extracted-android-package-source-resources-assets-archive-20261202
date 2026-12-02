package p616z8;

import android.os.Bundle;
import p268l9.C7480a;
import p329o9.C9171q;

/* JADX INFO: renamed from: z8.g */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C13759g implements C7480a.d {

    /* JADX INFO: renamed from: d */
    public static final C13759g f50170d = new C13759g(new C13758f());

    /* JADX INFO: renamed from: a */
    public final String f50171a = null;

    /* JADX INFO: renamed from: b */
    public final boolean f50172b;

    /* JADX INFO: renamed from: c */
    public final String f50173c;

    public C13759g(C13758f c13758f) {
        this.f50172b = c13758f.f50168a.booleanValue();
        this.f50173c = c13758f.f50169b;
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ String m52290b(C13759g c13759g) {
        String str = c13759g.f50171a;
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m52293a() {
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.f50172b);
        bundle.putString("log_session_id", this.f50173c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C13759g)) {
            return false;
        }
        C13759g c13759g = (C13759g) obj;
        return C9171q.m37480b(null, null) && this.f50172b == c13759g.f50172b && C9171q.m37480b(this.f50173c, c13759g.f50173c);
    }

    public final int hashCode() {
        return C9171q.m37481c(null, Boolean.valueOf(this.f50172b), this.f50173c);
    }
}
