package p128fb;

import java.util.Arrays;

/* JADX INFO: renamed from: fb.c4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5016c4 extends AbstractC5028e4 {

    /* JADX INFO: renamed from: a */
    public final String f20236a;

    public C5016c4(String str) {
        this.f20236a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int length;
        int length2;
        AbstractC5028e4 abstractC5028e4 = (AbstractC5028e4) obj;
        if (AbstractC5028e4.m23898c((byte) 96) != abstractC5028e4.zza()) {
            length = abstractC5028e4.zza();
            length2 = AbstractC5028e4.m23898c((byte) 96);
        } else {
            String str = this.f20236a;
            String str2 = ((C5016c4) abstractC5028e4).f20236a;
            if (str.length() == str2.length()) {
                return str.compareTo(str2);
            }
            length = str2.length();
            length2 = str.length();
        }
        return length2 - length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5016c4.class == obj.getClass()) {
            return this.f20236a.equals(((C5016c4) obj).f20236a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(AbstractC5028e4.m23898c((byte) 96)), this.f20236a});
    }

    public final String toString() {
        return "\"" + this.f20236a + "\"";
    }

    @Override // p128fb.AbstractC5028e4
    public final int zza() {
        return AbstractC5028e4.m23898c((byte) 96);
    }
}
