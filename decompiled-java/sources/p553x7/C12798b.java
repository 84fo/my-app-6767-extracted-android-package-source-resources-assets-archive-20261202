package p553x7;

import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: x7.b */
/* JADX INFO: loaded from: classes.dex */
public class C12798b {

    /* JADX INFO: renamed from: a */
    public f f46490a;

    /* JADX INFO: renamed from: b */
    public u f46491b;

    /* JADX INFO: renamed from: c */
    public boolean f46492c;

    /* JADX INFO: renamed from: x7.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46493a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f46494b;

        static {
            int[] iArr = new int[j.values().length];
            f46494b = iArr;
            try {
                iArr[j.first_child.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46494b[j.last_child.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46494b[j.only_child.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46494b[j.first_of_type.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46494b[j.last_of_type.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46494b[j.only_of_type.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46494b[j.root.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46494b[j.empty.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46494b[j.nth_child.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46494b[j.nth_last_child.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46494b[j.nth_of_type.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46494b[j.nth_last_of_type.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46494b[j.not.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f46494b[j.target.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f46494b[j.lang.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f46494b[j.link.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f46494b[j.visited.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f46494b[j.hover.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f46494b[j.active.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f46494b[j.focus.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f46494b[j.enabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f46494b[j.disabled.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f46494b[j.checked.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f46494b[j.indeterminate.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[c.values().length];
            f46493a = iArr2;
            try {
                iArr2[c.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f46493a[c.INCLUDES.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f46493a[c.DASHMATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: x7.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f46495a;

        /* JADX INFO: renamed from: b */
        public final c f46496b;

        /* JADX INFO: renamed from: c */
        public final String f46497c;

        public b(String str, c cVar, String str2) {
            this.f46495a = str;
            this.f46496b = cVar;
            this.f46497c = str2;
        }
    }

    /* JADX INFO: renamed from: x7.b$c */
    public enum c {
        EXISTS,
        EQUALS,
        INCLUDES,
        DASHMATCH
    }

    /* JADX INFO: renamed from: x7.b$d */
    public static class d extends C12807k.i {

        /* JADX INFO: renamed from: x7.b$d$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f46503a;

            /* JADX INFO: renamed from: b */
            public int f46504b;

            public a(int i10, int i11) {
                this.f46503a = i10;
                this.f46504b = i11;
            }
        }

        public d(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", BuildConfig.FLAVOR));
        }

        /* JADX INFO: renamed from: C */
        public final int m48702C(int i10) {
            if (i10 >= 48 && i10 <= 57) {
                return i10 - 48;
            }
            if (i10 >= 65 && i10 <= 70) {
                return i10 - 55;
            }
            if (i10 < 97 || i10 > 102) {
                return -1;
            }
            return i10 - 87;
        }

        /* JADX INFO: renamed from: D */
        public final a m48703D() {
            C12799c c12799cM48735c;
            a aVar;
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            if (!m49051f('(')) {
                return null;
            }
            m49045A();
            int i11 = 1;
            if (m49052g("odd")) {
                aVar = new a(2, 1);
            } else {
                if (m49052g("even")) {
                    aVar = new a(2, 0);
                } else {
                    int i12 = (!m49051f('+') && m49051f('-')) ? -1 : 1;
                    C12799c c12799cM48735c2 = C12799c.m48735c(this.f47031a, this.f47032b, this.f47033c, false);
                    if (c12799cM48735c2 != null) {
                        this.f47032b = c12799cM48735c2.m48736a();
                    }
                    if (m49051f('n') || m49051f('N')) {
                        if (c12799cM48735c2 == null) {
                            c12799cM48735c2 = new C12799c(1L, this.f47032b);
                        }
                        m49045A();
                        boolean zM49051f = m49051f('+');
                        if (!zM49051f && (zM49051f = m49051f('-'))) {
                            i11 = -1;
                        }
                        if (zM49051f) {
                            m49045A();
                            c12799cM48735c = C12799c.m48735c(this.f47031a, this.f47032b, this.f47033c, false);
                            if (c12799cM48735c == null) {
                                this.f47032b = i10;
                                return null;
                            }
                            this.f47032b = c12799cM48735c.m48736a();
                            int i13 = i11;
                            i11 = i12;
                            i12 = i13;
                        } else {
                            int i14 = i11;
                            i11 = i12;
                            i12 = i14;
                            c12799cM48735c = null;
                        }
                    } else {
                        c12799cM48735c = c12799cM48735c2;
                        c12799cM48735c2 = null;
                    }
                    aVar = new a(c12799cM48735c2 == null ? 0 : i11 * c12799cM48735c2.m48737d(), c12799cM48735c != null ? i12 * c12799cM48735c.m48737d() : 0);
                }
            }
            m49045A();
            if (m49051f(')')) {
                return aVar;
            }
            this.f47032b = i10;
            return null;
        }

        /* JADX INFO: renamed from: E */
        public final String m48704E() {
            if (m49053h()) {
                return null;
            }
            String strM49062q = m49062q();
            return strM49062q != null ? strM49062q : m48707H();
        }

        /* JADX INFO: renamed from: F */
        public String m48705F() {
            int iM48702C;
            if (m49053h()) {
                return null;
            }
            char cCharAt = this.f47031a.charAt(this.f47032b);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            this.f47032b++;
            int iIntValue = m49057l().intValue();
            while (iIntValue != -1 && iIntValue != cCharAt) {
                if (iIntValue == 92) {
                    iIntValue = m49057l().intValue();
                    if (iIntValue != -1) {
                        if (iIntValue == 10 || iIntValue == 13 || iIntValue == 12) {
                            iIntValue = m49057l().intValue();
                        } else {
                            int iM48702C2 = m48702C(iIntValue);
                            if (iM48702C2 != -1) {
                                for (int i10 = 1; i10 <= 5 && (iM48702C = m48702C((iIntValue = m49057l().intValue()))) != -1; i10++) {
                                    iM48702C2 = (iM48702C2 * 16) + iM48702C;
                                }
                                sb2.append((char) iM48702C2);
                            }
                        }
                    }
                }
                sb2.append((char) iIntValue);
                iIntValue = m49057l().intValue();
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: G */
        public final List<String> m48706G() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            if (!m49051f('(')) {
                return null;
            }
            m49045A();
            ArrayList arrayList = null;
            do {
                String strM48707H = m48707H();
                if (strM48707H == null) {
                    this.f47032b = i10;
                    return null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM48707H);
                m49045A();
            } while (m49071z());
            if (m49051f(')')) {
                return arrayList;
            }
            this.f47032b = i10;
            return null;
        }

        /* JADX INFO: renamed from: H */
        public String m48707H() {
            int iM48715P = m48715P();
            int i10 = this.f47032b;
            if (iM48715P == i10) {
                return null;
            }
            String strSubstring = this.f47031a.substring(i10, iM48715P);
            this.f47032b = iM48715P;
            return strSubstring;
        }

        /* JADX INFO: renamed from: I */
        public String m48708I() {
            char cCharAt;
            int iM48702C;
            StringBuilder sb2 = new StringBuilder();
            while (!m49053h() && (cCharAt = this.f47031a.charAt(this.f47032b)) != '\'' && cCharAt != '\"' && cCharAt != '(' && cCharAt != ')' && !m49056k(cCharAt) && !Character.isISOControl((int) cCharAt)) {
                this.f47032b++;
                if (cCharAt == '\\') {
                    if (!m49053h()) {
                        String str = this.f47031a;
                        int i10 = this.f47032b;
                        this.f47032b = i10 + 1;
                        cCharAt = str.charAt(i10);
                        if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                            int iM48702C2 = m48702C(cCharAt);
                            if (iM48702C2 != -1) {
                                for (int i11 = 1; i11 <= 5 && !m49053h() && (iM48702C = m48702C(this.f47031a.charAt(this.f47032b))) != -1; i11++) {
                                    this.f47032b++;
                                    iM48702C2 = (iM48702C2 * 16) + iM48702C;
                                }
                                sb2.append((char) iM48702C2);
                            }
                        }
                    }
                }
                sb2.append(cCharAt);
            }
            if (sb2.length() == 0) {
                return null;
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: J */
        public String m48709J() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            int iCharAt = this.f47031a.charAt(i10);
            int i11 = i10;
            while (iCharAt != -1 && iCharAt != 59 && iCharAt != 125 && iCharAt != 33 && !m49055j(iCharAt)) {
                if (!m49056k(iCharAt)) {
                    i11 = this.f47032b + 1;
                }
                iCharAt = m49046a();
            }
            if (this.f47032b > i10) {
                return this.f47031a.substring(i10, i11);
            }
            this.f47032b = i10;
            return null;
        }

        /* JADX INFO: renamed from: K */
        public final List<s> m48710K() {
            List<t> list;
            List<g> list2;
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            if (!m49051f('(')) {
                return null;
            }
            m49045A();
            List<s> listM48711L = m48711L();
            if (listM48711L == null) {
                this.f47032b = i10;
                return null;
            }
            if (!m49051f(')')) {
                this.f47032b = i10;
                return null;
            }
            Iterator<s> it = listM48711L.iterator();
            while (it.hasNext() && (list = it.next().f46562a) != null) {
                Iterator<t> it2 = list.iterator();
                while (it2.hasNext() && (list2 = it2.next().f46567d) != null) {
                    Iterator<g> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (it3.next() instanceof k) {
                            return null;
                        }
                    }
                }
            }
            return listM48711L;
        }

        /* JADX INFO: renamed from: L */
        public final List<s> m48711L() {
            a aVar = null;
            if (m49053h()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(1);
            s sVar = new s(aVar);
            while (!m49053h() && m48712M(sVar)) {
                if (m49071z()) {
                    arrayList.add(sVar);
                    sVar = new s(aVar);
                }
            }
            if (!sVar.m48730f()) {
                arrayList.add(sVar);
            }
            return arrayList;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX INFO: renamed from: M */
        public boolean m48712M(s sVar) throws C12797a {
            e eVar;
            t tVar;
            c cVar;
            String strM48704E;
            if (m49053h()) {
                return false;
            }
            int i10 = this.f47032b;
            if (sVar.m48730f()) {
                eVar = null;
            } else if (m49051f('>')) {
                eVar = e.CHILD;
                m49045A();
            } else if (m49051f('+')) {
                eVar = e.FOLLOWS;
                m49045A();
            } else {
                eVar = null;
            }
            if (m49051f('*')) {
                tVar = new t(eVar, null);
            } else {
                String strM48707H = m48707H();
                if (strM48707H != null) {
                    t tVar2 = new t(eVar, strM48707H);
                    sVar.m48727c();
                    tVar = tVar2;
                } else {
                    tVar = null;
                }
            }
            while (!m49053h()) {
                if (!m49051f('.')) {
                    if (!m49051f('#')) {
                        if (!m49051f('[')) {
                            if (!m49051f(':')) {
                                break;
                            }
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            m48714O(sVar, tVar);
                        } else {
                            if (tVar == null) {
                                tVar = new t(eVar, null);
                            }
                            m49045A();
                            String strM48707H2 = m48707H();
                            if (strM48707H2 == null) {
                                throw new C12797a("Invalid attribute simpleSelectors");
                            }
                            m49045A();
                            if (m49051f('=')) {
                                cVar = c.EQUALS;
                            } else if (m49052g("~=")) {
                                cVar = c.INCLUDES;
                            } else {
                                cVar = m49052g("|=") ? c.DASHMATCH : null;
                            }
                            if (cVar != null) {
                                m49045A();
                                strM48704E = m48704E();
                                if (strM48704E == null) {
                                    throw new C12797a("Invalid attribute simpleSelectors");
                                }
                                m49045A();
                            } else {
                                strM48704E = null;
                            }
                            if (!m49051f(']')) {
                                throw new C12797a("Invalid attribute simpleSelectors");
                            }
                            if (cVar == null) {
                                cVar = c.EXISTS;
                            }
                            tVar.m48732a(strM48707H2, cVar, strM48704E);
                            sVar.m48726b();
                        }
                    } else {
                        if (tVar == null) {
                            tVar = new t(eVar, null);
                        }
                        String strM48707H3 = m48707H();
                        if (strM48707H3 == null) {
                            throw new C12797a("Invalid \"#id\" simpleSelectors");
                        }
                        tVar.m48732a("id", c.EQUALS, strM48707H3);
                        sVar.m48728d();
                    }
                } else {
                    if (tVar == null) {
                        tVar = new t(eVar, null);
                    }
                    String strM48707H4 = m48707H();
                    if (strM48707H4 == null) {
                        throw new C12797a("Invalid \".class\" simpleSelectors");
                    }
                    tVar.m48732a("class", c.EQUALS, strM48707H4);
                    sVar.m48726b();
                }
            }
            if (tVar != null) {
                sVar.m48725a(tVar);
                return true;
            }
            this.f47032b = i10;
            return false;
        }

        /* JADX INFO: renamed from: N */
        public String m48713N() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            if (!m49052g("url(")) {
                return null;
            }
            m49045A();
            String strM48705F = m48705F();
            if (strM48705F == null) {
                strM48705F = m48708I();
            }
            if (strM48705F == null) {
                this.f47032b = i10;
                return null;
            }
            m49045A();
            if (m49053h() || m49052g(")")) {
                return strM48705F;
            }
            this.f47032b = i10;
            return null;
        }

        /* JADX INFO: renamed from: O */
        public final void m48714O(s sVar, t tVar) throws C12797a {
            g gVar;
            g hVar;
            g gVar2;
            String strM48707H = m48707H();
            if (strM48707H == null) {
                throw new C12797a("Invalid pseudo class");
            }
            j jVarM48717a = j.m48717a(strM48707H);
            a aVar = null;
            switch (a.f46494b[jVarM48717a.ordinal()]) {
                case 1:
                    g hVar2 = new h(0, 1, true, false, null);
                    sVar.m48726b();
                    gVar2 = hVar2;
                    gVar = gVar2;
                    tVar.m48733b(gVar);
                    return;
                case 2:
                    g hVar3 = new h(0, 1, false, false, null);
                    sVar.m48726b();
                    gVar = hVar3;
                    tVar.m48733b(gVar);
                    return;
                case 3:
                    g mVar = new m(false, null);
                    sVar.m48726b();
                    gVar = mVar;
                    tVar.m48733b(gVar);
                    return;
                case 4:
                    hVar = new h(0, 1, true, true, tVar.f46565b);
                    sVar.m48726b();
                    gVar = hVar;
                    tVar.m48733b(gVar);
                    return;
                case 5:
                    g hVar4 = new h(0, 1, false, true, tVar.f46565b);
                    sVar.m48726b();
                    gVar = hVar4;
                    tVar.m48733b(gVar);
                    return;
                case 6:
                    g mVar2 = new m(true, tVar.f46565b);
                    sVar.m48726b();
                    gVar = mVar2;
                    tVar.m48733b(gVar);
                    return;
                case 7:
                    g nVar = new n(aVar);
                    sVar.m48726b();
                    gVar = nVar;
                    tVar.m48733b(gVar);
                    return;
                case 8:
                    g iVar = new i(aVar);
                    sVar.m48726b();
                    gVar = iVar;
                    tVar.m48733b(gVar);
                    return;
                case 9:
                case 10:
                case 11:
                case 12:
                    boolean z10 = jVarM48717a == j.nth_child || jVarM48717a == j.nth_of_type;
                    boolean z11 = jVarM48717a == j.nth_of_type || jVarM48717a == j.nth_last_of_type;
                    a aVarM48703D = m48703D();
                    if (aVarM48703D == null) {
                        throw new C12797a("Invalid or missing parameter section for pseudo class: " + strM48707H);
                    }
                    hVar = new h(aVarM48703D.f46503a, aVarM48703D.f46504b, z10, z11, tVar.f46565b);
                    sVar.m48726b();
                    gVar = hVar;
                    tVar.m48733b(gVar);
                    return;
                case 13:
                    List<s> listM48710K = m48710K();
                    if (listM48710K == null) {
                        throw new C12797a("Invalid or missing parameter section for pseudo class: " + strM48707H);
                    }
                    k kVar = new k(listM48710K);
                    sVar.f46563b = kVar.m48718b();
                    gVar2 = kVar;
                    gVar = gVar2;
                    tVar.m48733b(gVar);
                    return;
                case 14:
                    g oVar = new o(aVar);
                    sVar.m48726b();
                    gVar = oVar;
                    tVar.m48733b(gVar);
                    return;
                case 15:
                    m48706G();
                    g lVar = new l(strM48707H);
                    sVar.m48726b();
                    gVar = lVar;
                    tVar.m48733b(gVar);
                    return;
                case 16:
                case 17:
                case MlKitException.UNSUPPORTED /* 18 */:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    g lVar2 = new l(strM48707H);
                    sVar.m48726b();
                    gVar = lVar2;
                    tVar.m48733b(gVar);
                    return;
                default:
                    throw new C12797a("Unsupported pseudo class: " + strM48707H);
            }
        }

        /* JADX INFO: renamed from: P */
        public final int m48715P() {
            int i10;
            if (m49053h()) {
                return this.f47032b;
            }
            int i11 = this.f47032b;
            int iCharAt = this.f47031a.charAt(i11);
            if (iCharAt == 45) {
                iCharAt = m49046a();
            }
            if ((iCharAt < 65 || iCharAt > 90) && ((iCharAt < 97 || iCharAt > 122) && iCharAt != 95)) {
                i10 = i11;
            } else {
                int iM49046a = m49046a();
                while (true) {
                    if ((iM49046a < 65 || iM49046a > 90) && ((iM49046a < 97 || iM49046a > 122) && !((iM49046a >= 48 && iM49046a <= 57) || iM49046a == 45 || iM49046a == 95))) {
                        break;
                    }
                    iM49046a = m49046a();
                }
                i10 = this.f47032b;
            }
            this.f47032b = i11;
            return i10;
        }
    }

    /* JADX INFO: renamed from: x7.b$e */
    public enum e {
        DESCENDANT,
        CHILD,
        FOLLOWS
    }

    /* JADX INFO: renamed from: x7.b$f */
    public enum f {
        all,
        aural,
        braille,
        embossed,
        handheld,
        print,
        projection,
        screen,
        speech,
        tty,
        tv
    }

    /* JADX INFO: renamed from: x7.b$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        boolean mo48716a(q qVar, C12803g.l0 l0Var);
    }

    /* JADX INFO: renamed from: x7.b$h */
    public static class h implements g {

        /* JADX INFO: renamed from: a */
        public int f46521a;

        /* JADX INFO: renamed from: b */
        public int f46522b;

        /* JADX INFO: renamed from: c */
        public boolean f46523c;

        /* JADX INFO: renamed from: d */
        public boolean f46524d;

        /* JADX INFO: renamed from: e */
        public String f46525e;

        public h(int i10, int i11, boolean z10, boolean z11, String str) {
            this.f46521a = i10;
            this.f46522b = i11;
            this.f46523c = z10;
            this.f46524d = z11;
            this.f46525e = str;
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            int i10;
            int i11;
            String strMo48772n = (this.f46524d && this.f46525e == null) ? l0Var.mo48772n() : this.f46525e;
            C12803g.j0 j0Var = l0Var.f46775b;
            if (j0Var != null) {
                Iterator<C12803g.n0> it = j0Var.getChildren().iterator();
                i10 = 0;
                i11 = 0;
                while (it.hasNext()) {
                    C12803g.l0 l0Var2 = (C12803g.l0) it.next();
                    if (l0Var2 == l0Var) {
                        i10 = i11;
                    }
                    if (strMo48772n == null || l0Var2.mo48772n().equals(strMo48772n)) {
                        i11++;
                    }
                }
            } else {
                i10 = 0;
                i11 = 1;
            }
            int i12 = this.f46523c ? i10 + 1 : i11 - i10;
            int i13 = this.f46521a;
            if (i13 == 0) {
                return i12 == this.f46522b;
            }
            int i14 = this.f46522b;
            return (i12 - i14) % i13 == 0 && (Integer.signum(i12 - i14) == 0 || Integer.signum(i12 - this.f46522b) == Integer.signum(this.f46521a));
        }

        public String toString() {
            String str = this.f46523c ? BuildConfig.FLAVOR : "last-";
            return this.f46524d ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(this.f46521a), Integer.valueOf(this.f46522b), this.f46525e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(this.f46521a), Integer.valueOf(this.f46522b));
        }
    }

    /* JADX INFO: renamed from: x7.b$i */
    public static class i implements g {
        public i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            return !(l0Var instanceof C12803g.j0) || ((C12803g.j0) l0Var).getChildren().size() == 0;
        }

        public String toString() {
            return "empty";
        }

        public /* synthetic */ i(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: x7.b$j */
    public enum j {
        target,
        root,
        nth_child,
        nth_last_child,
        nth_of_type,
        nth_last_of_type,
        first_child,
        last_child,
        first_of_type,
        last_of_type,
        only_child,
        only_of_type,
        empty,
        not,
        lang,
        link,
        visited,
        hover,
        active,
        focus,
        enabled,
        disabled,
        checked,
        indeterminate,
        UNSUPPORTED;


        /* JADX INFO: renamed from: z */
        public static final Map<String, j> f46552z = new HashMap();

        static {
            for (j jVar : values()) {
                if (jVar != UNSUPPORTED) {
                    f46552z.put(jVar.name().replace('_', '-'), jVar);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static j m48717a(String str) {
            j jVar = f46552z.get(str);
            return jVar != null ? jVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: renamed from: x7.b$k */
    public static class k implements g {

        /* JADX INFO: renamed from: a */
        public List<s> f46553a;

        public k(List<s> list) {
            this.f46553a = list;
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            Iterator<s> it = this.f46553a.iterator();
            while (it.hasNext()) {
                if (C12798b.m48691l(qVar, it.next(), l0Var)) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        public int m48718b() {
            Iterator<s> it = this.f46553a.iterator();
            int i10 = Integer.MIN_VALUE;
            while (it.hasNext()) {
                int i11 = it.next().f46563b;
                if (i11 > i10) {
                    i10 = i11;
                }
            }
            return i10;
        }

        public String toString() {
            return "not(" + this.f46553a + ")";
        }
    }

    /* JADX INFO: renamed from: x7.b$l */
    public static class l implements g {

        /* JADX INFO: renamed from: a */
        public String f46554a;

        public l(String str) {
            this.f46554a = str;
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            return false;
        }

        public String toString() {
            return this.f46554a;
        }
    }

    /* JADX INFO: renamed from: x7.b$m */
    public static class m implements g {

        /* JADX INFO: renamed from: a */
        public boolean f46555a;

        /* JADX INFO: renamed from: b */
        public String f46556b;

        public m(boolean z10, String str) {
            this.f46555a = z10;
            this.f46556b = str;
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            int i10;
            String strMo48772n = (this.f46555a && this.f46556b == null) ? l0Var.mo48772n() : this.f46556b;
            C12803g.j0 j0Var = l0Var.f46775b;
            if (j0Var != null) {
                Iterator<C12803g.n0> it = j0Var.getChildren().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    C12803g.l0 l0Var2 = (C12803g.l0) it.next();
                    if (strMo48772n == null || l0Var2.mo48772n().equals(strMo48772n)) {
                        i10++;
                    }
                }
            } else {
                i10 = 1;
            }
            return i10 == 1;
        }

        public String toString() {
            return this.f46555a ? String.format("only-of-type <%s>", this.f46556b) : String.format("only-child", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: x7.b$n */
    public static class n implements g {
        public n() {
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            return l0Var.f46775b == null;
        }

        public String toString() {
            return "root";
        }

        public /* synthetic */ n(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: x7.b$o */
    public static class o implements g {
        public o() {
        }

        @Override // p553x7.C12798b.g
        /* JADX INFO: renamed from: a */
        public boolean mo48716a(q qVar, C12803g.l0 l0Var) {
            return qVar != null && l0Var == qVar.f46560a;
        }

        public String toString() {
            return "target";
        }

        public /* synthetic */ o(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: x7.b$p */
    public static class p {

        /* JADX INFO: renamed from: a */
        public s f46557a;

        /* JADX INFO: renamed from: b */
        public C12803g.e0 f46558b;

        /* JADX INFO: renamed from: c */
        public u f46559c;

        public p(s sVar, C12803g.e0 e0Var, u uVar) {
            this.f46557a = sVar;
            this.f46558b = e0Var;
            this.f46559c = uVar;
        }

        public String toString() {
            return String.valueOf(this.f46557a) + " {...} (src=" + this.f46559c + ")";
        }
    }

    /* JADX INFO: renamed from: x7.b$q */
    public static class q {

        /* JADX INFO: renamed from: a */
        public C12803g.l0 f46560a;

        public String toString() {
            C12803g.l0 l0Var = this.f46560a;
            return l0Var != null ? String.format("<%s id=\"%s\">", l0Var.mo48772n(), this.f46560a.f46764c) : BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: x7.b$r */
    public static class r {

        /* JADX INFO: renamed from: a */
        public List<p> f46561a = null;

        /* JADX INFO: renamed from: a */
        public void m48719a(p pVar) {
            if (this.f46561a == null) {
                this.f46561a = new ArrayList();
            }
            for (int i10 = 0; i10 < this.f46561a.size(); i10++) {
                if (this.f46561a.get(i10).f46557a.f46563b > pVar.f46557a.f46563b) {
                    this.f46561a.add(i10, pVar);
                    return;
                }
            }
            this.f46561a.add(pVar);
        }

        /* JADX INFO: renamed from: b */
        public void m48720b(r rVar) {
            if (rVar.f46561a == null) {
                return;
            }
            if (this.f46561a == null) {
                this.f46561a = new ArrayList(rVar.f46561a.size());
            }
            Iterator<p> it = rVar.f46561a.iterator();
            while (it.hasNext()) {
                m48719a(it.next());
            }
        }

        /* JADX INFO: renamed from: c */
        public List<p> m48721c() {
            return this.f46561a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m48722d() {
            List<p> list = this.f46561a;
            return list == null || list.isEmpty();
        }

        /* JADX INFO: renamed from: e */
        public void m48723e(u uVar) {
            List<p> list = this.f46561a;
            if (list == null) {
                return;
            }
            Iterator<p> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f46559c == uVar) {
                    it.remove();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public int m48724f() {
            List<p> list = this.f46561a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public String toString() {
            if (this.f46561a == null) {
                return BuildConfig.FLAVOR;
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<p> it = this.f46561a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString());
                sb2.append('\n');
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: x7.b$t */
    public static class t {

        /* JADX INFO: renamed from: a */
        public e f46564a;

        /* JADX INFO: renamed from: b */
        public String f46565b;

        /* JADX INFO: renamed from: c */
        public List<b> f46566c = null;

        /* JADX INFO: renamed from: d */
        public List<g> f46567d = null;

        public t(e eVar, String str) {
            this.f46564a = null;
            this.f46565b = null;
            this.f46564a = eVar == null ? e.DESCENDANT : eVar;
            this.f46565b = str;
        }

        /* JADX INFO: renamed from: a */
        public void m48732a(String str, c cVar, String str2) {
            if (this.f46566c == null) {
                this.f46566c = new ArrayList();
            }
            this.f46566c.add(new b(str, cVar, str2));
        }

        /* JADX INFO: renamed from: b */
        public void m48733b(g gVar) {
            if (this.f46567d == null) {
                this.f46567d = new ArrayList();
            }
            this.f46567d.add(gVar);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            e eVar = this.f46564a;
            if (eVar == e.CHILD) {
                sb2.append("> ");
            } else if (eVar == e.FOLLOWS) {
                sb2.append("+ ");
            }
            String str = this.f46565b;
            if (str == null) {
                str = "*";
            }
            sb2.append(str);
            List<b> list = this.f46566c;
            if (list != null) {
                for (b bVar : list) {
                    sb2.append('[');
                    sb2.append(bVar.f46495a);
                    int i10 = a.f46493a[bVar.f46496b.ordinal()];
                    if (i10 == 1) {
                        sb2.append('=');
                        sb2.append(bVar.f46497c);
                    } else if (i10 == 2) {
                        sb2.append("~=");
                        sb2.append(bVar.f46497c);
                    } else if (i10 == 3) {
                        sb2.append("|=");
                        sb2.append(bVar.f46497c);
                    }
                    sb2.append(']');
                }
            }
            List<g> list2 = this.f46567d;
            if (list2 != null) {
                for (g gVar : list2) {
                    sb2.append(':');
                    sb2.append(gVar);
                }
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: x7.b$u */
    public enum u {
        Document,
        RenderOptions
    }

    public C12798b(u uVar) {
        this(f.screen, uVar);
    }

    /* JADX INFO: renamed from: a */
    public static int m48685a(List<C12803g.j0> list, int i10, C12803g.l0 l0Var) {
        int i11 = 0;
        if (i10 < 0) {
            return 0;
        }
        C12803g.j0 j0Var = list.get(i10);
        C12803g.j0 j0Var2 = l0Var.f46775b;
        if (j0Var != j0Var2) {
            return -1;
        }
        Iterator<C12803g.n0> it = j0Var2.getChildren().iterator();
        while (it.hasNext()) {
            if (it.next() == l0Var) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m48686b(String str, f fVar) {
        d dVar = new d(str);
        dVar.m49045A();
        return m48687c(m48689h(dVar), fVar);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m48687c(List<f> list, f fVar) {
        for (f fVar2 : list) {
            if (fVar2 == f.all || fVar2 == fVar) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static List<String> m48688f(String str) {
        d dVar = new d(str);
        ArrayList arrayList = null;
        while (!dVar.m49053h()) {
            String strM49063r = dVar.m49063r();
            if (strM49063r != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strM49063r);
                dVar.m49045A();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static List<f> m48689h(d dVar) {
        String strM49068w;
        ArrayList arrayList = new ArrayList();
        while (!dVar.m49053h() && (strM49068w = dVar.m49068w()) != null) {
            try {
                arrayList.add(f.valueOf(strM49068w));
            } catch (IllegalArgumentException unused) {
            }
            if (!dVar.m49071z()) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m48690k(q qVar, s sVar, int i10, List<C12803g.j0> list, int i11, C12803g.l0 l0Var) {
        t tVarM48729e = sVar.m48729e(i10);
        if (!m48693n(qVar, tVarM48729e, list, i11, l0Var)) {
            return false;
        }
        e eVar = tVarM48729e.f46564a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 >= 0) {
                if (m48692m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
                i11--;
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m48692m(qVar, sVar, i10 - 1, list, i11);
        }
        int iM48685a = m48685a(list, i11, l0Var);
        if (iM48685a <= 0) {
            return false;
        }
        return m48690k(qVar, sVar, i10 - 1, list, i11, (C12803g.l0) l0Var.f46775b.getChildren().get(iM48685a - 1));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m48691l(q qVar, s sVar, C12803g.l0 l0Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj = l0Var.f46775b; obj != null; obj = ((C12803g.n0) obj).f46775b) {
            arrayList.add(0, obj);
        }
        int size = arrayList.size() - 1;
        return sVar.m48731g() == 1 ? m48693n(qVar, sVar.m48729e(0), arrayList, size, l0Var) : m48690k(qVar, sVar, sVar.m48731g() - 1, arrayList, size, l0Var);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m48692m(q qVar, s sVar, int i10, List<C12803g.j0> list, int i11) {
        t tVarM48729e = sVar.m48729e(i10);
        C12803g.l0 l0Var = (C12803g.l0) list.get(i11);
        if (!m48693n(qVar, tVarM48729e, list, i11, l0Var)) {
            return false;
        }
        e eVar = tVarM48729e.f46564a;
        if (eVar == e.DESCENDANT) {
            if (i10 == 0) {
                return true;
            }
            while (i11 > 0) {
                i11--;
                if (m48692m(qVar, sVar, i10 - 1, list, i11)) {
                    return true;
                }
            }
            return false;
        }
        if (eVar == e.CHILD) {
            return m48692m(qVar, sVar, i10 - 1, list, i11 - 1);
        }
        int iM48685a = m48685a(list, i11, l0Var);
        if (iM48685a <= 0) {
            return false;
        }
        return m48690k(qVar, sVar, i10 - 1, list, i11, (C12803g.l0) l0Var.f46775b.getChildren().get(iM48685a - 1));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m48693n(q qVar, t tVar, List<C12803g.j0> list, int i10, C12803g.l0 l0Var) {
        List<String> list2;
        String str = tVar.f46565b;
        if (str != null && !str.equals(l0Var.mo48772n().toLowerCase(Locale.US))) {
            return false;
        }
        List<b> list3 = tVar.f46566c;
        if (list3 != null) {
            for (b bVar : list3) {
                String str2 = bVar.f46495a;
                str2.getClass();
                if (str2.equals("id")) {
                    if (!bVar.f46497c.equals(l0Var.f46764c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = l0Var.f46768g) == null || !list2.contains(bVar.f46497c)) {
                    return false;
                }
            }
        }
        List<g> list4 = tVar.f46567d;
        if (list4 == null) {
            return true;
        }
        Iterator<g> it = list4.iterator();
        while (it.hasNext()) {
            if (!it.next().mo48716a(qVar, l0Var)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static void m48694p(String str, Object... objArr) {
        Log.w("CSSParser", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: d */
    public r m48695d(String str) {
        d dVar = new d(str);
        dVar.m49045A();
        return m48699j(dVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m48696e(r rVar, d dVar) throws C12797a {
        String strM48707H = dVar.m48707H();
        dVar.m49045A();
        if (strM48707H == null) {
            throw new C12797a("Invalid '@' rule");
        }
        if (!this.f46492c && strM48707H.equals("media")) {
            List<f> listM48689h = m48689h(dVar);
            if (!dVar.m49051f('{')) {
                throw new C12797a("Invalid @media rule: missing rule set");
            }
            dVar.m49045A();
            if (m48687c(listM48689h, this.f46490a)) {
                this.f46492c = true;
                rVar.m48720b(m48699j(dVar));
                this.f46492c = false;
            } else {
                m48699j(dVar);
            }
            if (!dVar.m49053h() && !dVar.m49051f('}')) {
                throw new C12797a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f46492c || !strM48707H.equals("import")) {
            m48694p("Ignoring @%s rule", strM48707H);
            m48700o(dVar);
        } else {
            String strM48713N = dVar.m48713N();
            if (strM48713N == null) {
                strM48713N = dVar.m48705F();
            }
            if (strM48713N == null) {
                throw new C12797a("Invalid @import rule: expected string or url()");
            }
            dVar.m49045A();
            m48689h(dVar);
            if (!dVar.m49053h() && !dVar.m49051f(';')) {
                throw new C12797a("Invalid @media rule: expected '}' at end of rule set");
            }
            C12803g.m48750k();
        }
        dVar.m49045A();
    }

    /* JADX INFO: renamed from: g */
    public final C12803g.e0 m48697g(d dVar) throws C12797a {
        C12803g.e0 e0Var = new C12803g.e0();
        do {
            String strM48707H = dVar.m48707H();
            dVar.m49045A();
            if (!dVar.m49051f(':')) {
                throw new C12797a("Expected ':'");
            }
            dVar.m49045A();
            String strM48709J = dVar.m48709J();
            if (strM48709J == null) {
                throw new C12797a("Expected property value");
            }
            dVar.m49045A();
            if (dVar.m49051f('!')) {
                dVar.m49045A();
                if (!dVar.m49052g("important")) {
                    throw new C12797a("Malformed rule set: found unexpected '!'");
                }
                dVar.m49045A();
            }
            dVar.m49051f(';');
            C12807k.m48935S0(e0Var, strM48707H, strM48709J);
            dVar.m49045A();
            if (dVar.m49053h()) {
                break;
            }
        } while (!dVar.m49051f('}'));
        return e0Var;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m48698i(r rVar, d dVar) throws C12797a {
        List listM48711L = dVar.m48711L();
        if (listM48711L == null || listM48711L.isEmpty()) {
            return false;
        }
        if (!dVar.m49051f('{')) {
            throw new C12797a("Malformed rule block: expected '{'");
        }
        dVar.m49045A();
        C12803g.e0 e0VarM48697g = m48697g(dVar);
        dVar.m49045A();
        Iterator it = listM48711L.iterator();
        while (it.hasNext()) {
            rVar.m48719a(new p((s) it.next(), e0VarM48697g, this.f46491b));
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final r m48699j(d dVar) {
        r rVar = new r();
        while (!dVar.m49053h()) {
            try {
                if (!dVar.m49052g("<!--") && !dVar.m49052g("-->")) {
                    if (!dVar.m49051f('@')) {
                        if (!m48698i(rVar, dVar)) {
                            break;
                        }
                    } else {
                        m48696e(rVar, dVar);
                    }
                }
            } catch (C12797a e10) {
                Log.e("CSSParser", "CSS parser terminated early due to error: " + e10.getMessage());
                return rVar;
            }
        }
        return rVar;
    }

    /* JADX INFO: renamed from: o */
    public final void m48700o(d dVar) {
        int i10 = 0;
        while (!dVar.m49053h()) {
            int iIntValue = dVar.m49057l().intValue();
            if (iIntValue == 59 && i10 == 0) {
                return;
            }
            if (iIntValue == 123) {
                i10++;
            } else if (iIntValue == 125 && i10 > 0 && (i10 = i10 - 1) == 0) {
                return;
            }
        }
    }

    public C12798b(f fVar, u uVar) {
        this.f46492c = false;
        this.f46490a = fVar;
        this.f46491b = uVar;
    }

    /* JADX INFO: renamed from: x7.b$s */
    public static class s {

        /* JADX INFO: renamed from: a */
        public List<t> f46562a;

        /* JADX INFO: renamed from: b */
        public int f46563b;

        public s() {
            this.f46562a = null;
            this.f46563b = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m48725a(t tVar) {
            if (this.f46562a == null) {
                this.f46562a = new ArrayList();
            }
            this.f46562a.add(tVar);
        }

        /* JADX INFO: renamed from: b */
        public void m48726b() {
            this.f46563b += 1000;
        }

        /* JADX INFO: renamed from: c */
        public void m48727c() {
            this.f46563b++;
        }

        /* JADX INFO: renamed from: d */
        public void m48728d() {
            this.f46563b += 1000000;
        }

        /* JADX INFO: renamed from: e */
        public t m48729e(int i10) {
            return this.f46562a.get(i10);
        }

        /* JADX INFO: renamed from: f */
        public boolean m48730f() {
            List<t> list = this.f46562a;
            return list == null || list.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        public int m48731g() {
            List<t> list = this.f46562a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator<t> it = this.f46562a.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(' ');
            }
            sb2.append('[');
            sb2.append(this.f46563b);
            sb2.append(']');
            return sb2.toString();
        }

        public /* synthetic */ s(a aVar) {
            this();
        }
    }
}
