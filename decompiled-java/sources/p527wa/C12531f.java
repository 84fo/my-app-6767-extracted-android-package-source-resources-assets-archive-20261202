package p527wa;

import android.content.Context;

/* JADX INFO: renamed from: wa.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12531f extends AbstractC12539j {

    /* JADX INFO: renamed from: a */
    public final Context f45867a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12555r f45868b;

    public C12531f(Context context, InterfaceC12555r interfaceC12555r) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f45867a = context;
        this.f45868b = interfaceC12555r;
    }

    @Override // p527wa.AbstractC12539j
    /* JADX INFO: renamed from: a */
    public final Context mo48095a() {
        return this.f45867a;
    }

    @Override // p527wa.AbstractC12539j
    /* JADX INFO: renamed from: b */
    public final InterfaceC12555r mo48096b() {
        return this.f45868b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC12539j) {
            AbstractC12539j abstractC12539j = (AbstractC12539j) obj;
            if (this.f45867a.equals(abstractC12539j.mo48095a()) && this.f45868b.equals(abstractC12539j.mo48096b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f45867a.hashCode() ^ 1000003) * 1000003) ^ this.f45868b.hashCode();
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f45867a.toString() + ", hermeticFileOverrides=" + this.f45868b.toString() + "}";
    }
}
