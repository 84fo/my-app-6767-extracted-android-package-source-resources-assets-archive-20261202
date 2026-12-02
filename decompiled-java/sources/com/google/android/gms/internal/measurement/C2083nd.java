package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.nd */
/* JADX INFO: loaded from: classes.dex */
public final class C2083nd {
    /* JADX INFO: renamed from: a */
    public static String m11015a(AbstractC2043la abstractC2043la) {
        StringBuilder sb2 = new StringBuilder(abstractC2043la.mo10609d());
        for (int i10 = 0; i10 < abstractC2043la.mo10609d(); i10++) {
            byte bMo10607b = abstractC2043la.mo10607b(i10);
            if (bMo10607b == 34) {
                sb2.append("\\\"");
            } else if (bMo10607b == 39) {
                sb2.append("\\'");
            } else if (bMo10607b != 92) {
                switch (bMo10607b) {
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
                        if (bMo10607b < 32 || bMo10607b > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bMo10607b >>> 6) & 3) + 48));
                            sb2.append((char) (((bMo10607b >>> 3) & 7) + 48));
                            sb2.append((char) ((bMo10607b & 7) + 48));
                        } else {
                            sb2.append((char) bMo10607b);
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
