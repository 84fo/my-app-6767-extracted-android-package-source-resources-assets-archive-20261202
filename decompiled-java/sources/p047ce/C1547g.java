package p047ce;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: renamed from: ce.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C1547g extends AbstractC1543e {

    /* JADX INFO: renamed from: a */
    public final int f6438a;

    /* JADX INFO: renamed from: b */
    public final int f6439b;

    /* JADX INFO: renamed from: c */
    public final int f6440c;

    /* JADX INFO: renamed from: d */
    public final long f6441d;

    /* JADX INFO: renamed from: e */
    public final long f6442e;

    /* JADX INFO: renamed from: f */
    public final List f6443f;

    /* JADX INFO: renamed from: g */
    public final List f6444g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f6445h;

    /* JADX INFO: renamed from: i */
    public final List f6446i;

    public C1547g(int i10, int i11, int i12, long j10, long j11, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.f6438a = i10;
        this.f6439b = i11;
        this.f6440c = i12;
        this.f6441d = j10;
        this.f6442e = j11;
        this.f6443f = list;
        this.f6444g = list2;
        this.f6445h = pendingIntent;
        this.f6446i = list3;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: a */
    public final long mo8291a() {
        return this.f6441d;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: c */
    public final int mo8292c() {
        return this.f6440c;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1543e) {
            AbstractC1543e abstractC1543e = (AbstractC1543e) obj;
            if (this.f6438a == abstractC1543e.mo8297h() && this.f6439b == abstractC1543e.mo8298i() && this.f6440c == abstractC1543e.mo8292c() && this.f6441d == abstractC1543e.mo8291a() && this.f6442e == abstractC1543e.mo8299j() && ((list = this.f6443f) != null ? list.equals(abstractC1543e.mo8301l()) : abstractC1543e.mo8301l() == null) && ((list2 = this.f6444g) != null ? list2.equals(abstractC1543e.mo8300k()) : abstractC1543e.mo8300k() == null) && ((pendingIntent = this.f6445h) != null ? pendingIntent.equals(abstractC1543e.mo8296g()) : abstractC1543e.mo8296g() == null) && ((list3 = this.f6446i) != null ? list3.equals(abstractC1543e.mo8302m()) : abstractC1543e.mo8302m() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p047ce.AbstractC1543e
    @Deprecated
    /* JADX INFO: renamed from: g */
    public final PendingIntent mo8296g() {
        return this.f6445h;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: h */
    public final int mo8297h() {
        return this.f6438a;
    }

    public final int hashCode() {
        int i10 = ((((this.f6438a ^ 1000003) * 1000003) ^ this.f6439b) * 1000003) ^ this.f6440c;
        long j10 = this.f6441d;
        long j11 = j10 ^ (j10 >>> 32);
        long j12 = this.f6442e;
        long j13 = (j12 >>> 32) ^ j12;
        List list = this.f6443f;
        int iHashCode = ((((((i10 * 1000003) ^ ((int) j11)) * 1000003) ^ ((int) j13)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f6444g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.f6445h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.f6446i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: i */
    public final int mo8298i() {
        return this.f6439b;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: j */
    public final long mo8299j() {
        return this.f6442e;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: k */
    public final List mo8300k() {
        return this.f6444g;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: l */
    public final List mo8301l() {
        return this.f6443f;
    }

    @Override // p047ce.AbstractC1543e
    /* JADX INFO: renamed from: m */
    public final List mo8302m() {
        return this.f6446i;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.f6438a + ", status=" + this.f6439b + ", errorCode=" + this.f6440c + ", bytesDownloaded=" + this.f6441d + ", totalBytesToDownload=" + this.f6442e + ", moduleNamesNullable=" + String.valueOf(this.f6443f) + ", languagesNullable=" + String.valueOf(this.f6444g) + ", resolutionIntent=" + String.valueOf(this.f6445h) + ", splitFileIntents=" + String.valueOf(this.f6446i) + "}";
    }
}
