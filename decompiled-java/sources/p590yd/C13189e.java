package p590yd;

import android.app.PendingIntent;

/* JADX INFO: renamed from: yd.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13189e extends AbstractC13186b {

    /* JADX INFO: renamed from: a */
    public final PendingIntent f48351a;

    /* JADX INFO: renamed from: b */
    public final boolean f48352b;

    public C13189e(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f48351a = pendingIntent;
        this.f48352b = z10;
    }

    @Override // p590yd.AbstractC13186b
    /* JADX INFO: renamed from: a */
    public final PendingIntent mo50387a() {
        return this.f48351a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13186b) {
            AbstractC13186b abstractC13186b = (AbstractC13186b) obj;
            if (this.f48351a.equals(abstractC13186b.mo50387a()) && this.f48352b == abstractC13186b.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f48351a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f48352b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f48351a.toString() + ", isNoOp=" + this.f48352b + "}";
    }

    @Override // p590yd.AbstractC13186b
    public final boolean zzb() {
        return this.f48352b;
    }
}
