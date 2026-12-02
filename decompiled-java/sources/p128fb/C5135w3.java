package p128fb;

import java.util.Arrays;

/* JADX INFO: renamed from: fb.w3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5135w3 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final boolean f20437a;

    public C5135w3(boolean z10) {
        this.f20437a = z10;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (AbstractC5028e4.m23898c((byte) -32) != abstractC5028e4.zza()) {
            return AbstractC5028e4.m23898c((byte) -32) - abstractC5028e4.zza();
        }
        return (true != this.f20437a ? 20 : 21) - (true != ((C5135w3) abstractC5028e4).f20437a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5135w3.class == obj.getClass() && this.f20437a == ((C5135w3) obj).f20437a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC5028e4.m23898c((byte) -32)), Boolean.valueOf(this.f20437a)});
    }

    public final String toString() {
        return Boolean.toString(this.f20437a);
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c((byte) -32);
    }
}
