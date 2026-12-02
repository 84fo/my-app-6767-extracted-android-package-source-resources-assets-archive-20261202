package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2799l1 {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l1$a */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC2785h f11014a;

        public a(AbstractC2785h abstractC2785h) {
            this.f11014a = abstractC2785h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2799l1.b
        /* JADX INFO: renamed from: a */
        public byte mo14316a(int i10) {
            return this.f11014a.mo13918b(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2799l1.b
        public int size() {
            return this.f11014a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.l1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo14316a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    public static String m14313a(AbstractC2785h abstractC2785h) {
        return m14314b(new a(abstractC2785h));
    }

    /* JADX INFO: renamed from: b */
    public static String m14314b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo14316a = bVar.mo14316a(i10);
            if (bMo14316a == 34) {
                sb2.append("\\\"");
            } else if (bMo14316a == 39) {
                sb2.append("\\'");
            } else if (bMo14316a != 92) {
                switch (bMo14316a) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bMo14316a < 32 || bMo14316a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo14316a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo14316a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo14316a & 7) + 48));
                        } else {
                            sb2.append((char) bMo14316a);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m14315c(String str) {
        return m14313a(AbstractC2785h.m13914g(str));
    }
}
