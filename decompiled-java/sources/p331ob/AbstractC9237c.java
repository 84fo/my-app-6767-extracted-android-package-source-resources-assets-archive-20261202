package p331ob;

import com.google.android.gms.internal.measurement.C1999j4;
import com.google.android.gms.internal.measurement.C2110p4;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9237c {

    /* JADX INFO: renamed from: a */
    public final String f35058a;

    /* JADX INFO: renamed from: b */
    public final int f35059b;

    /* JADX INFO: renamed from: c */
    public Boolean f35060c;

    /* JADX INFO: renamed from: d */
    public Boolean f35061d;

    /* JADX INFO: renamed from: e */
    public Long f35062e;

    /* JADX INFO: renamed from: f */
    public Long f35063f;

    public AbstractC9237c(String str, int i10) {
        this.f35058a = str;
        this.f35059b = i10;
    }

    /* JADX INFO: renamed from: d */
    public static Boolean m37633d(String str, int i10, boolean z10, String str2, List list, String str3, C9227b6 c9227b6) {
        if (i10 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z10 && i10 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i10 - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z10 ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (c9227b6 != null) {
                        c9227b6.m37624r().m38562b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Boolean m37634e(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    /* JADX INFO: renamed from: f */
    public static Boolean m37635f(String str, C2110p4 c2110p4, C9227b6 c9227b6) {
        List list;
        C9177s.m37507l(c2110p4);
        if (str == null || !c2110p4.m11065F() || c2110p4.m11072O() == 1 || (c2110p4.m11072O() != 7 ? !c2110p4.m11066G() : c2110p4.m11071L() == 0)) {
            return null;
        }
        int iM11072O = c2110p4.m11072O();
        boolean zM11069J = c2110p4.m11069J();
        String strM11067H = (zM11069J || iM11072O == 2 || iM11072O == 7) ? c2110p4.m11067H() : c2110p4.m11067H().toUpperCase(Locale.ENGLISH);
        if (c2110p4.m11071L() == 0) {
            list = null;
        } else {
            List listM11070K = c2110p4.m11070K();
            if (!zM11069J) {
                ArrayList arrayList = new ArrayList(listM11070K.size());
                Iterator it = listM11070K.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listM11070K = Collections.unmodifiableList(arrayList);
            }
            list = listM11070K;
        }
        return m37633d(str, iM11072O, zM11069J, strM11067H, list, iM11072O == 2 ? strM11067H : null, c9227b6);
    }

    /* JADX INFO: renamed from: g */
    public static Boolean m37636g(long j10, C1999j4 c1999j4) {
        try {
            return m37639j(new BigDecimal(j10), c1999j4, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Boolean m37637h(double d10, C1999j4 c1999j4) {
        try {
            return m37639j(new BigDecimal(d10), c1999j4, Math.ulp(d10));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Boolean m37638i(String str, C1999j4 c1999j4) {
        if (!C9219af.m37575O(str)) {
            return null;
        }
        try {
            return m37639j(new BigDecimal(str), c1999j4, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Boolean m37639j(BigDecimal bigDecimal, C1999j4 c1999j4, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        C9177s.m37507l(c1999j4);
        if (c1999j4.m10684F()) {
            if (c1999j4.m10693R() != 1) {
                if (c1999j4.m10693R() == 5) {
                    if (!c1999j4.m10689K() || !c1999j4.m10691M()) {
                        return null;
                    }
                } else if (!c1999j4.m10687I()) {
                    return null;
                }
                int iM10693R = c1999j4.m10693R();
                if (c1999j4.m10693R() == 5) {
                    if (C9219af.m37575O(c1999j4.m10690L()) && C9219af.m37575O(c1999j4.m10692N())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(c1999j4.m10690L());
                            bigDecimal4 = new BigDecimal(c1999j4.m10692N());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!C9219af.m37575O(c1999j4.m10688J())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(c1999j4.m10688J());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iM10693R == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i10 = iM10693R - 1;
                if (i10 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i10 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i10 != 3) {
                    if (i10 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d10 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo37609a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo37610b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo37611c();
}
