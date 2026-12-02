package p128fb;

/* JADX INFO: renamed from: fb.t3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5117t3 {
    /* JADX INFO: renamed from: a */
    public static String m24023a(AbstractC5075m3 abstractC5075m3) {
        StringBuilder sb2 = new StringBuilder(abstractC5075m3.mo23919d());
        for (int i10 = 0; i10 < abstractC5075m3.mo23919d(); i10++) {
            byte bMo23917b = abstractC5075m3.mo23917b(i10);
            if (bMo23917b == 34) {
                sb2.append("\\\"");
            } else if (bMo23917b == 39) {
                sb2.append("\\'");
            } else if (bMo23917b != 92) {
                switch (bMo23917b) {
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
                        if (bMo23917b < 32 || bMo23917b > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo23917b >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo23917b >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo23917b & 7) + 48));
                        } else {
                            sb2.append((char) bMo23917b);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
