package p118f1;

import android.net.Uri;

/* JADX INFO: renamed from: f1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4794h extends AbstractC4836v {

    /* JADX INFO: renamed from: a */
    public final Uri f19199a;

    public C4794h(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.f19199a = uri;
    }

    @Override // p118f1.AbstractC4836v
    /* JADX INFO: renamed from: a */
    public Uri mo22718a() {
        return this.f19199a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4836v) {
            return this.f19199a.equals(((AbstractC4836v) obj).mo22718a());
        }
        return false;
    }

    public int hashCode() {
        return this.f19199a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "OutputResults{outputUri=" + this.f19199a + "}";
    }
}
