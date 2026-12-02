package p329o9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import p268l9.C7480a;

/* JADX INFO: renamed from: o9.z */
/* JADX INFO: loaded from: classes.dex */
public class C9198z implements C7480a.d {

    /* JADX INFO: renamed from: b */
    @NonNull
    public static final C9198z f34971b = m37545a().m37547a();

    /* JADX INFO: renamed from: a */
    public final String f34972a;

    /* JADX INFO: renamed from: o9.z$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f34973a;

        public /* synthetic */ a(C9130c0 c9130c0) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C9198z m37547a() {
            return new C9198z(this.f34973a, null);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m37548b(String str) {
            this.f34973a = str;
            return this;
        }
    }

    public /* synthetic */ C9198z(String str, C9133d0 c9133d0) {
        this.f34972a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m37545a() {
        return new a(null);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final Bundle m37546b() {
        Bundle bundle = new Bundle();
        String str = this.f34972a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9198z) {
            return C9171q.m37480b(this.f34972a, ((C9198z) obj).f34972a);
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f34972a);
    }
}
