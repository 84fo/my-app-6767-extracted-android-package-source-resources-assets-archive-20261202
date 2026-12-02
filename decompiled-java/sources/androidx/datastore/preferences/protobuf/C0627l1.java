package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0627l1 {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$a */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC0610g f2640a;

        public a(AbstractC0610g abstractC0610g) {
            this.f2640a = abstractC0610g;
        }

        @Override // androidx.datastore.preferences.protobuf.C0627l1.b
        /* JADX INFO: renamed from: a */
        public byte mo3115a(int i10) {
            return this.f2640a.mo2688b(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.C0627l1.b
        public int size() {
            return this.f2640a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo3115a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    public static String m3112a(AbstractC0610g abstractC0610g) {
        return m3113b(new a(abstractC0610g));
    }

    /* JADX INFO: renamed from: b */
    public static String m3113b(b bVar) {
        StringBuilder sb2 = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo3115a = bVar.mo3115a(i10);
            if (bMo3115a == 34) {
                sb2.append("\\\"");
            } else if (bMo3115a == 39) {
                sb2.append("\\'");
            } else if (bMo3115a != 92) {
                switch (bMo3115a) {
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
                        if (bMo3115a < 32 || bMo3115a > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo3115a >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo3115a >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo3115a & 7) + 48));
                        } else {
                            sb2.append((char) bMo3115a);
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
    public static String m3114c(String str) {
        return m3112a(AbstractC0610g.m2684g(str));
    }
}
