package p583y5;

import android.app.Notification;

/* JADX INFO: renamed from: y5.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13110k {

    /* JADX INFO: renamed from: a */
    public final int f48098a;

    /* JADX INFO: renamed from: b */
    public final int f48099b;

    /* JADX INFO: renamed from: c */
    public final Notification f48100c;

    public C13110k(int i10, Notification notification, int i11) {
        this.f48098a = i10;
        this.f48100c = notification;
        this.f48099b = i11;
    }

    /* JADX INFO: renamed from: a */
    public int m50125a() {
        return this.f48099b;
    }

    /* JADX INFO: renamed from: b */
    public Notification m50126b() {
        return this.f48100c;
    }

    /* JADX INFO: renamed from: c */
    public int m50127c() {
        return this.f48098a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13110k.class != obj.getClass()) {
            return false;
        }
        C13110k c13110k = (C13110k) obj;
        if (this.f48098a == c13110k.f48098a && this.f48099b == c13110k.f48099b) {
            return this.f48100c.equals(c13110k.f48100c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f48098a * 31) + this.f48099b) * 31) + this.f48100c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f48098a + ", mForegroundServiceType=" + this.f48099b + ", mNotification=" + this.f48100c + '}';
    }
}
