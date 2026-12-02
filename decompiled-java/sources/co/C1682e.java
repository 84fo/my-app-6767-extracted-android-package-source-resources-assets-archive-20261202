package co;

import com.appsflyer.share.attribution.RequestError;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import p156go.C5974i;

/* JADX INFO: renamed from: co.e */
/* JADX INFO: loaded from: classes3.dex */
public class C1682e {
    /* JADX INFO: renamed from: a */
    public static boolean m9126a(char c10) {
        switch (c10) {
            case '!':
            case '\"':
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case '$':
            case '%':
            case '&':
            case '\'':
            case RequestError.NETWORK_FAILURE /* 40 */:
            case RequestError.NO_DEV_KEY /* 41 */:
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (c10) {
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case '?':
                    case Barcode.FORMAT_EAN_8 /* 64 */:
                        return true;
                    default:
                        switch (c10) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                            case '_':
                            case '`':
                                return true;
                            default:
                                switch (c10) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9127b(C5974i c5974i) {
        char cM26266l;
        if (!c5974i.m26260e()) {
            return false;
        }
        if (!c5974i.m26264i('<')) {
            return m9128c(c5974i);
        }
        while (c5974i.m26260e() && (cM26266l = c5974i.m26266l()) != '\n' && cM26266l != '<') {
            if (cM26266l == '>') {
                c5974i.m26263h();
                return true;
            }
            if (cM26266l != '\\') {
                c5974i.m26263h();
            } else {
                c5974i.m26263h();
                if (m9126a(c5974i.m26266l())) {
                    c5974i.m26263h();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m9128c(C5974i c5974i) {
        int i10 = 0;
        boolean z10 = true;
        while (c5974i.m26260e()) {
            char cM26266l = c5974i.m26266l();
            if (cM26266l == ' ') {
                return !z10;
            }
            if (cM26266l == '\\') {
                c5974i.m26263h();
                if (m9126a(c5974i.m26266l())) {
                    c5974i.m26263h();
                }
            } else if (cM26266l == '(') {
                i10++;
                if (i10 > 32) {
                    return false;
                }
                c5974i.m26263h();
            } else if (cM26266l != ')') {
                if (Character.isISOControl(cM26266l)) {
                    return !z10;
                }
                c5974i.m26263h();
            } else {
                if (i10 == 0) {
                    return true;
                }
                i10--;
                c5974i.m26263h();
            }
            z10 = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m9129d(C5974i c5974i) {
        while (c5974i.m26260e()) {
            switch (c5974i.m26266l()) {
                case '[':
                    return false;
                case '\\':
                    c5974i.m26263h();
                    if (m9126a(c5974i.m26266l())) {
                        c5974i.m26263h();
                    }
                    break;
                case ']':
                    return true;
                default:
                    c5974i.m26263h();
                    break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9130e(C5974i c5974i) {
        if (!c5974i.m26260e()) {
            return false;
        }
        char cM26266l = c5974i.m26266l();
        char c10 = '\"';
        if (cM26266l != '\"') {
            c10 = '\'';
            if (cM26266l != '\'') {
                if (cM26266l != '(') {
                    return false;
                }
                c10 = ')';
            }
        }
        c5974i.m26263h();
        if (!m9131f(c5974i, c10) || !c5974i.m26260e()) {
            return false;
        }
        c5974i.m26263h();
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m9131f(C5974i c5974i, char c10) {
        while (c5974i.m26260e()) {
            char cM26266l = c5974i.m26266l();
            if (cM26266l == '\\') {
                c5974i.m26263h();
                if (m9126a(c5974i.m26266l())) {
                    c5974i.m26263h();
                }
            } else {
                if (cM26266l == c10) {
                    return true;
                }
                if (c10 == ')' && cM26266l == '(') {
                    return false;
                }
                c5974i.m26263h();
            }
        }
        return true;
    }
}
