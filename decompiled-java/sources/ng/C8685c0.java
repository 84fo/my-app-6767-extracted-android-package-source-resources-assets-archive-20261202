package ng;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: ng.c0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8685c0 {
    /* JADX INFO: renamed from: a */
    public static void m35630a(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal m35631b(String str) {
        m35630a(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: " + str);
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m35632c(String str) {
        m35630a(str);
        return new BigInteger(str);
    }
}
