package p551x4;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: x4.a */
/* JADX INFO: loaded from: classes.dex */
public class C12790a implements InterfaceC12791b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12791b f46464a;

    /* JADX INFO: renamed from: b */
    public int f46465b = 0;

    /* JADX INFO: renamed from: c */
    public int f46466c = -1;

    /* JADX INFO: renamed from: d */
    public int f46467d = -1;

    /* JADX INFO: renamed from: e */
    public Object f46468e = null;

    public C12790a(@NonNull InterfaceC12791b interfaceC12791b) {
        this.f46464a = interfaceC12791b;
    }

    @Override // p551x4.InterfaceC12791b
    /* JADX INFO: renamed from: a */
    public void mo4599a(int i10, int i11) {
        int i12;
        if (this.f46465b == 1 && i10 >= (i12 = this.f46466c)) {
            int i13 = this.f46467d;
            if (i10 <= i12 + i13) {
                this.f46467d = i13 + i11;
                this.f46466c = Math.min(i10, i12);
                return;
            }
        }
        m48666e();
        this.f46466c = i10;
        this.f46467d = i11;
        this.f46465b = 1;
    }

    @Override // p551x4.InterfaceC12791b
    /* JADX INFO: renamed from: b */
    public void mo4600b(int i10, int i11) {
        int i12;
        if (this.f46465b == 2 && (i12 = this.f46466c) >= i10 && i12 <= i10 + i11) {
            this.f46467d += i11;
            this.f46466c = i10;
        } else {
            m48666e();
            this.f46466c = i10;
            this.f46467d = i11;
            this.f46465b = 2;
        }
    }

    @Override // p551x4.InterfaceC12791b
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: c */
    public void mo4601c(int i10, int i11, Object obj) {
        int i12;
        if (this.f46465b == 3) {
            int i13 = this.f46466c;
            int i14 = this.f46467d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f46468e == obj) {
                this.f46466c = Math.min(i10, i13);
                this.f46467d = Math.max(i14 + i13, i12) - this.f46466c;
                return;
            }
        }
        m48666e();
        this.f46466c = i10;
        this.f46467d = i11;
        this.f46468e = obj;
        this.f46465b = 3;
    }

    @Override // p551x4.InterfaceC12791b
    /* JADX INFO: renamed from: d */
    public void mo4602d(int i10, int i11) {
        m48666e();
        this.f46464a.mo4602d(i10, i11);
    }

    /* JADX INFO: renamed from: e */
    public void m48666e() {
        int i10 = this.f46465b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f46464a.mo4599a(this.f46466c, this.f46467d);
        } else if (i10 == 2) {
            this.f46464a.mo4600b(this.f46466c, this.f46467d);
        } else if (i10 == 3) {
            this.f46464a.mo4601c(this.f46466c, this.f46467d, this.f46468e);
        }
        this.f46468e = null;
        this.f46465b = 0;
    }
}
