package p317nv;

import com.github.luben.zstd.BuildConfig;
import mv.C8392d;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: nv.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0000*\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0013\u0010\r\u001a\u00020\u0000*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\f*\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\f*\u00020\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u001b\u0010\u0014\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0018\u001a\u00020\u0005*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lmv/d;", BuildConfig.FLAVOR, "h", "(Lmv/d;)Ljava/lang/String;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "b", "(J)I", "Lmv/d$b;", "d", "(Lmv/d$b;)Lmv/d;", "c", "Lmv/d$a;", "a", "(Lmv/d$a;)Lmv/d;", "e", "(Lmv/d$a;)Lmv/d$a;", "f", "Lmv/y;", "headers", "g", "(Lmv/d$b;Lmv/y;)Lmv/d;", "characters", "startIndex", "i", "(Ljava/lang/String;Ljava/lang/String;I)I", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9052j {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C8392d m36944a(@NotNull C8392d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return new C8392d(aVar.getNoCache(), aVar.getNoStore(), aVar.getMaxAgeSeconds(), -1, false, false, false, aVar.getMaxStaleSeconds(), aVar.getMinFreshSeconds(), aVar.getOnlyIfCached(), aVar.getNoTransform(), aVar.getImmutable(), null);
    }

    /* JADX INFO: renamed from: b */
    public static final int m36945b(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j10;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final C8392d m36946c(@NotNull C8392d.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        C8392d.a aVarM34268l = new C8392d.a().m34268l();
        C7321a.Companion companion2 = C7321a.INSTANCE;
        return aVarM34268l.m34266j(C7322b.m30699p(Integer.MAX_VALUE, EnumC13960b.SECONDS)).m34257a();
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final C8392d m36947d(@NotNull C8392d.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return new C8392d.a().m34267k().m34257a();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final C8392d.a m36948e(@NotNull C8392d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.m34269m(true);
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final C8392d.a m36949f(@NotNull C8392d.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.m34270n(true);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x0181  */
    /* JADX WARN: Code duplicated, block: B:67:0x0189  */
    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C8392d m36950g(@NotNull C8392d.Companion companion, @NotNull C8422y c8422y) {
        int iM36952i;
        int iM36952i2;
        boolean z10;
        String string;
        int i10;
        String str;
        String string2;
        C8422y headers = c8422y;
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        int size = headers.size();
        boolean z11 = true;
        boolean z12 = true;
        int i11 = 0;
        String str2 = null;
        boolean z13 = false;
        boolean z14 = false;
        int iM36988D = -1;
        int iM36988D2 = -1;
        boolean z15 = false;
        boolean z16 = false;
        boolean z17 = false;
        int iM36988D3 = -1;
        int iM36988D4 = -1;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        while (i11 < size) {
            String strM34574c = headers.m34574c(i11);
            String strM34577g = headers.m34577g(i11);
            if (C7318x.m30622E(strM34574c, "Cache-Control", z11)) {
                if (str2 == null) {
                    str2 = strM34577g;
                }
                iM36952i = 0;
                while (iM36952i < strM34577g.length()) {
                    iM36952i2 = m36952i(strM34577g, "=,;", iM36952i);
                    String strSubstring = strM34577g.substring(iM36952i, iM36952i2);
                    z10 = z11;
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    string = StringsKt.m30509n1(strSubstring).toString();
                    if (iM36952i2 != strM34577g.length()) {
                        i10 = size;
                        if (strM34577g.charAt(iM36952i2) == ',' && strM34577g.charAt(iM36952i2) != ';') {
                            int iM37013u = C9056n.m37013u(strM34577g, iM36952i2 + 1);
                            if (iM37013u >= strM34577g.length() || strM34577g.charAt(iM37013u) != '\"') {
                                str = strM34577g;
                                iM36952i = m36952i(str, ",;", iM37013u);
                                String strSubstring2 = str.substring(iM37013u, iM36952i);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                string2 = StringsKt.m30509n1(strSubstring2).toString();
                            } else {
                                int i12 = iM37013u + 1;
                                String str3 = strM34577g;
                                int iM0 = StringsKt.m30506m0(str3, '\"', i12, false, 4, null);
                                str = str3;
                                String strSubstring3 = str.substring(i12, iM0);
                                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                iM36952i = iM0 + 1;
                                string2 = strSubstring3;
                            }
                        }
                        if (C7318x.m30622E("no-cache", string, z10)) {
                            z11 = z10;
                            z13 = z11;
                        } else if (C7318x.m30622E("no-store", string, z10)) {
                            z11 = z10;
                            z14 = z11;
                        } else {
                            if (C7318x.m30622E("max-age", string, z10)) {
                                iM36988D = C9056n.m36988D(string2, -1);
                            } else if (C7318x.m30622E("s-maxage", string, z10)) {
                                iM36988D2 = C9056n.m36988D(string2, -1);
                            } else if (C7318x.m30622E("private", string, z10)) {
                                z11 = z10;
                                z15 = z11;
                            } else if (C7318x.m30622E("public", string, z10)) {
                                z11 = z10;
                                z16 = z11;
                            } else if (C7318x.m30622E("must-revalidate", string, z10)) {
                                z11 = z10;
                                z17 = z11;
                            } else if (C7318x.m30622E("max-stale", string, z10)) {
                                iM36988D3 = C9056n.m36988D(string2, Integer.MAX_VALUE);
                            } else if (C7318x.m30622E("min-fresh", string, z10)) {
                                iM36988D4 = C9056n.m36988D(string2, -1);
                            } else if (C7318x.m30622E("only-if-cached", string, z10)) {
                                z11 = z10;
                                z18 = z11;
                            } else if (C7318x.m30622E("no-transform", string, z10)) {
                                z11 = z10;
                                z19 = z11;
                            } else if (C7318x.m30622E("immutable", string, z10)) {
                                z11 = z10;
                                z20 = z11;
                            }
                            z11 = z10;
                        }
                        strM34577g = str;
                        size = i10;
                    } else {
                        i10 = size;
                    }
                    str = strM34577g;
                    iM36952i = iM36952i2 + 1;
                    string2 = null;
                    if (C7318x.m30622E("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (C7318x.m30622E("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (C7318x.m30622E("max-age", string, z10)) {
                            iM36988D = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("s-maxage", string, z10)) {
                            iM36988D2 = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (C7318x.m30622E("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (C7318x.m30622E("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (C7318x.m30622E("max-stale", string, z10)) {
                            iM36988D3 = C9056n.m36988D(string2, Integer.MAX_VALUE);
                        } else if (C7318x.m30622E("min-fresh", string, z10)) {
                            iM36988D4 = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (C7318x.m30622E("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (C7318x.m30622E("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strM34577g = str;
                    size = i10;
                }
                i11++;
                headers = c8422y;
                z11 = z11;
                size = size;
            } else {
                if (C7318x.m30622E(strM34574c, "Pragma", z11)) {
                }
                i11++;
                headers = c8422y;
                z11 = z11;
                size = size;
            }
            z12 = false;
            iM36952i = 0;
            while (iM36952i < strM34577g.length()) {
                iM36952i2 = m36952i(strM34577g, "=,;", iM36952i);
                String strSubstring4 = strM34577g.substring(iM36952i, iM36952i2);
                z10 = z11;
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                string = StringsKt.m30509n1(strSubstring4).toString();
                if (iM36952i2 != strM34577g.length()) {
                    i10 = size;
                    if (strM34577g.charAt(iM36952i2) == ',') {
                    }
                    if (C7318x.m30622E("no-cache", string, z10)) {
                        z11 = z10;
                        z13 = z11;
                    } else if (C7318x.m30622E("no-store", string, z10)) {
                        z11 = z10;
                        z14 = z11;
                    } else {
                        if (C7318x.m30622E("max-age", string, z10)) {
                            iM36988D = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("s-maxage", string, z10)) {
                            iM36988D2 = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("private", string, z10)) {
                            z11 = z10;
                            z15 = z11;
                        } else if (C7318x.m30622E("public", string, z10)) {
                            z11 = z10;
                            z16 = z11;
                        } else if (C7318x.m30622E("must-revalidate", string, z10)) {
                            z11 = z10;
                            z17 = z11;
                        } else if (C7318x.m30622E("max-stale", string, z10)) {
                            iM36988D3 = C9056n.m36988D(string2, Integer.MAX_VALUE);
                        } else if (C7318x.m30622E("min-fresh", string, z10)) {
                            iM36988D4 = C9056n.m36988D(string2, -1);
                        } else if (C7318x.m30622E("only-if-cached", string, z10)) {
                            z11 = z10;
                            z18 = z11;
                        } else if (C7318x.m30622E("no-transform", string, z10)) {
                            z11 = z10;
                            z19 = z11;
                        } else if (C7318x.m30622E("immutable", string, z10)) {
                            z11 = z10;
                            z20 = z11;
                        }
                        z11 = z10;
                    }
                    strM34577g = str;
                    size = i10;
                } else {
                    i10 = size;
                }
                str = strM34577g;
                iM36952i = iM36952i2 + 1;
                string2 = null;
                if (C7318x.m30622E("no-cache", string, z10)) {
                    z11 = z10;
                    z13 = z11;
                } else if (C7318x.m30622E("no-store", string, z10)) {
                    z11 = z10;
                    z14 = z11;
                } else {
                    if (C7318x.m30622E("max-age", string, z10)) {
                        iM36988D = C9056n.m36988D(string2, -1);
                    } else if (C7318x.m30622E("s-maxage", string, z10)) {
                        iM36988D2 = C9056n.m36988D(string2, -1);
                    } else if (C7318x.m30622E("private", string, z10)) {
                        z11 = z10;
                        z15 = z11;
                    } else if (C7318x.m30622E("public", string, z10)) {
                        z11 = z10;
                        z16 = z11;
                    } else if (C7318x.m30622E("must-revalidate", string, z10)) {
                        z11 = z10;
                        z17 = z11;
                    } else if (C7318x.m30622E("max-stale", string, z10)) {
                        iM36988D3 = C9056n.m36988D(string2, Integer.MAX_VALUE);
                    } else if (C7318x.m30622E("min-fresh", string, z10)) {
                        iM36988D4 = C9056n.m36988D(string2, -1);
                    } else if (C7318x.m30622E("only-if-cached", string, z10)) {
                        z11 = z10;
                        z18 = z11;
                    } else if (C7318x.m30622E("no-transform", string, z10)) {
                        z11 = z10;
                        z19 = z11;
                    } else if (C7318x.m30622E("immutable", string, z10)) {
                        z11 = z10;
                        z20 = z11;
                    }
                    z11 = z10;
                }
                strM34577g = str;
                size = i10;
            }
            i11++;
            headers = c8422y;
            z11 = z11;
            size = size;
        }
        return new C8392d(z13, z14, iM36988D, iM36988D2, z15, z16, z17, iM36988D3, iM36988D4, z18, z19, z20, !z12 ? null : str2);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public static final String m36951h(@NotNull C8392d c8392d) {
        Intrinsics.checkNotNullParameter(c8392d, "<this>");
        String headerValue = c8392d.getHeaderValue();
        if (headerValue != null) {
            return headerValue;
        }
        StringBuilder sb2 = new StringBuilder();
        if (c8392d.getNoCache()) {
            sb2.append("no-cache, ");
        }
        if (c8392d.getNoStore()) {
            sb2.append("no-store, ");
        }
        if (c8392d.getMaxAgeSeconds() != -1) {
            sb2.append("max-age=");
            sb2.append(c8392d.getMaxAgeSeconds());
            sb2.append(", ");
        }
        if (c8392d.getSMaxAgeSeconds() != -1) {
            sb2.append("s-maxage=");
            sb2.append(c8392d.getSMaxAgeSeconds());
            sb2.append(", ");
        }
        if (c8392d.getIsPrivate()) {
            sb2.append("private, ");
        }
        if (c8392d.getIsPublic()) {
            sb2.append("public, ");
        }
        if (c8392d.getMustRevalidate()) {
            sb2.append("must-revalidate, ");
        }
        if (c8392d.getMaxStaleSeconds() != -1) {
            sb2.append("max-stale=");
            sb2.append(c8392d.getMaxStaleSeconds());
            sb2.append(", ");
        }
        if (c8392d.getMinFreshSeconds() != -1) {
            sb2.append("min-fresh=");
            sb2.append(c8392d.getMinFreshSeconds());
            sb2.append(", ");
        }
        if (c8392d.getOnlyIfCached()) {
            sb2.append("only-if-cached, ");
        }
        if (c8392d.getNoTransform()) {
            sb2.append("no-transform, ");
        }
        if (c8392d.getImmutable()) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        Intrinsics.checkNotNullExpressionValue(sb2.delete(sb2.length() - 2, sb2.length()), "delete(...)");
        String string = sb2.toString();
        c8392d.m34256n(string);
        return string;
    }

    /* JADX INFO: renamed from: i */
    public static final int m36952i(String str, String str2, int i10) {
        int length = str.length();
        while (i10 < length) {
            if (StringsKt.m30480Z(str2, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return str.length();
    }
}
