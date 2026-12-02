package ng;

/* JADX INFO: renamed from: ng.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C8714y {

    /* JADX INFO: renamed from: a */
    public static final int f33201a = m35710a();

    /* JADX INFO: renamed from: a */
    public static int m35710a() {
        return m35714e(System.getProperty("java.version"));
    }

    /* JADX INFO: renamed from: b */
    public static int m35711b(String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb2.append(cCharAt);
            }
            return Integer.parseInt(sb2.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m35712c() {
        return f33201a >= 9;
    }

    /* JADX INFO: renamed from: d */
    public static int m35713d(String str) {
        try {
            String[] strArrSplit = str.split("[._]", 3);
            int i10 = Integer.parseInt(strArrSplit[0]);
            return (i10 != 1 || strArrSplit.length <= 1) ? i10 : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m35714e(String str) {
        int iM35713d = m35713d(str);
        if (iM35713d == -1) {
            iM35713d = m35711b(str);
        }
        if (iM35713d == -1) {
            return 6;
        }
        return iM35713d;
    }
}
