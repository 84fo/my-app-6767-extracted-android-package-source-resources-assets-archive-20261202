package p297n0;

import android.os.SystemClock;
import p144g0.C5547p1;
import p144g0.C5577x;
import p144g0.InterfaceC5496c2;

/* JADX INFO: renamed from: n0.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8575z0 implements InterfaceC5496c2.b {

    /* JADX INFO: renamed from: a */
    public final int f32798a;

    /* JADX INFO: renamed from: b */
    public final int f32799b;

    /* JADX INFO: renamed from: c */
    public final long f32800c;

    /* JADX INFO: renamed from: d */
    public final Throwable f32801d;

    public C8575z0(long j10, int i10, Throwable th2) {
        this.f32800c = SystemClock.elapsedRealtime() - j10;
        this.f32799b = i10;
        if (th2 instanceof C8495j1.b) {
            this.f32798a = 2;
            this.f32801d = th2;
            return;
        }
        if (!(th2 instanceof C5547p1)) {
            this.f32798a = 0;
            this.f32801d = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.f32801d = th2;
        if (th2 instanceof C5577x) {
            this.f32798a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.f32798a = 1;
        } else {
            this.f32798a = 0;
        }
    }

    @Override // p144g0.InterfaceC5496c2.b
    /* JADX INFO: renamed from: n */
    public int mo25045n() {
        return this.f32798a;
    }

    @Override // p144g0.InterfaceC5496c2.b
    /* JADX INFO: renamed from: o */
    public Throwable mo25046o() {
        return this.f32801d;
    }

    @Override // p144g0.InterfaceC5496c2.b
    /* JADX INFO: renamed from: p */
    public long mo25047p() {
        return this.f32800c;
    }
}
