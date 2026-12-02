package wf;

import androidx.annotation.NonNull;
import tf.C11369c;
import tf.C11370d;
import tf.InterfaceC11374h;

/* JADX INFO: renamed from: wf.i */
/* JADX INFO: loaded from: classes2.dex */
public class C12581i implements InterfaceC11374h {

    /* JADX INFO: renamed from: a */
    public boolean f45949a = false;

    /* JADX INFO: renamed from: b */
    public boolean f45950b = false;

    /* JADX INFO: renamed from: c */
    public C11370d f45951c;

    /* JADX INFO: renamed from: d */
    public final C12578f f45952d;

    public C12581i(C12578f c12578f) {
        this.f45952d = c12578f;
    }

    /* JADX INFO: renamed from: a */
    public final void m48156a() {
        if (this.f45949a) {
            throw new C11369c("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f45949a = true;
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    public InterfaceC11374h add(String str) {
        m48156a();
        this.f45952d.m48137d(this.f45951c, str, this.f45950b);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m48157b(C11370d c11370d, boolean z10) {
        this.f45949a = false;
        this.f45951c = c11370d;
        this.f45950b = z10;
    }

    @Override // tf.InterfaceC11374h
    @NonNull
    public InterfaceC11374h add(boolean z10) {
        m48156a();
        this.f45952d.m48142i(this.f45951c, z10, this.f45950b);
        return this;
    }
}
