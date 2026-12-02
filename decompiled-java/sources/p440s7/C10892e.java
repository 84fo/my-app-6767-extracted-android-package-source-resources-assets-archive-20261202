package p440s7;

import com.google.mlkit.common.MlKitException;
import java.io.EOFException;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: s7.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C10892e extends AbstractC10890c {

    /* JADX INFO: renamed from: n */
    public static final C4728h f40366n = C4728h.m22441e("'\\");

    /* JADX INFO: renamed from: o */
    public static final C4728h f40367o = C4728h.m22441e("\"\\");

    /* JADX INFO: renamed from: p */
    public static final C4728h f40368p = C4728h.m22441e("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q */
    public static final C4728h f40369q = C4728h.m22441e("\n\r");

    /* JADX INFO: renamed from: r */
    public static final C4728h f40370r = C4728h.m22441e("*/");

    /* JADX INFO: renamed from: h */
    public final InterfaceC4726g f40371h;

    /* JADX INFO: renamed from: i */
    public final C4722e f40372i;

    /* JADX INFO: renamed from: j */
    public int f40373j = 0;

    /* JADX INFO: renamed from: k */
    public long f40374k;

    /* JADX INFO: renamed from: l */
    public int f40375l;

    /* JADX INFO: renamed from: m */
    public String f40376m;

    public C10892e(InterfaceC4726g interfaceC4726g) {
        if (interfaceC4726g == null) {
            throw new NullPointerException("source == null");
        }
        this.f40371h = interfaceC4726g;
        this.f40372i = interfaceC4726g.getBufferField();
        m43022r(6);
    }

    /* JADX INFO: renamed from: A */
    public final void m43031A() throws C10889b {
        if (!this.f40351e) {
            throw m43027z("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: E */
    public final int m43032E() throws EOFException, C10889b {
        int[] iArr = this.f40348b;
        int i10 = this.f40347a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM43035L = m43035L(true);
            this.f40372i.readByte();
            if (iM43035L != 44) {
                if (iM43035L != 59) {
                    if (iM43035L != 93) {
                        throw m43027z("Unterminated array");
                    }
                    this.f40373j = 4;
                    return 4;
                }
                m43031A();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM43035L2 = m43035L(true);
                    this.f40372i.readByte();
                    if (iM43035L2 != 44) {
                        if (iM43035L2 != 59) {
                            if (iM43035L2 != 125) {
                                throw m43027z("Unterminated object");
                            }
                            this.f40373j = 2;
                            return 2;
                        }
                        m43031A();
                    }
                }
                int iM43035L3 = m43035L(true);
                if (iM43035L3 == 34) {
                    this.f40372i.readByte();
                    this.f40373j = 13;
                    return 13;
                }
                if (iM43035L3 == 39) {
                    this.f40372i.readByte();
                    m43031A();
                    this.f40373j = 12;
                    return 12;
                }
                if (iM43035L3 != 125) {
                    m43031A();
                    if (!m43034K((char) iM43035L3)) {
                        throw m43027z("Expected name");
                    }
                    this.f40373j = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw m43027z("Expected name");
                }
                this.f40372i.readByte();
                this.f40373j = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM43035L4 = m43035L(true);
                this.f40372i.readByte();
                if (iM43035L4 != 58) {
                    if (iM43035L4 != 61) {
                        throw m43027z("Expected ':'");
                    }
                    m43031A();
                    if (this.f40371h.request(1L) && this.f40372i.m22409o(0L) == 62) {
                        this.f40372i.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (m43035L(false) == -1) {
                    this.f40373j = 18;
                    return 18;
                }
                m43031A();
            } else if (i11 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM43035L5 = m43035L(true);
        if (iM43035L5 == 34) {
            this.f40372i.readByte();
            this.f40373j = 9;
            return 9;
        }
        if (iM43035L5 == 39) {
            m43031A();
            this.f40372i.readByte();
            this.f40373j = 8;
            return 8;
        }
        if (iM43035L5 != 44 && iM43035L5 != 59) {
            if (iM43035L5 == 91) {
                this.f40372i.readByte();
                this.f40373j = 3;
                return 3;
            }
            if (iM43035L5 != 93) {
                if (iM43035L5 == 123) {
                    this.f40372i.readByte();
                    this.f40373j = 1;
                    return 1;
                }
                int iM43038Q = m43038Q();
                if (iM43038Q != 0) {
                    return iM43038Q;
                }
                int iM43039T = m43039T();
                if (iM43039T != 0) {
                    return iM43039T;
                }
                if (!m43034K(this.f40372i.m22409o(0L))) {
                    throw m43027z("Expected value");
                }
                m43031A();
                this.f40373j = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f40372i.readByte();
                this.f40373j = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m43027z("Unexpected value");
        }
        m43031A();
        this.f40373j = 7;
        return 7;
    }

    /* JADX INFO: renamed from: I */
    public final int m43033I(String str, AbstractC10890c.a aVar) {
        int length = aVar.f40353a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f40353a[i10])) {
                this.f40373j = 0;
                this.f40349c[this.f40347a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m43034K(int i10) throws C10889b {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m43031A();
        return false;
    }

    /* JADX INFO: renamed from: L */
    public final int m43035L(boolean z10) throws EOFException, C10889b {
        byte bM22409o;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f40371h.request(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM22409o = this.f40372i.m22409o(i10);
                if (bM22409o == 10 || bM22409o == 32 || bM22409o == 13 || bM22409o == 9) {
                    i10 = i11;
                }
            }
            this.f40372i.skip(i10);
            if (bM22409o == 47) {
                if (this.f40371h.request(2L)) {
                    m43031A();
                    byte bM22409o2 = this.f40372i.m22409o(1L);
                    if (bM22409o2 == 42) {
                        this.f40372i.readByte();
                        this.f40372i.readByte();
                        if (!m43042c0()) {
                            throw m43027z("Unterminated comment");
                        }
                    } else if (bM22409o2 == 47) {
                        this.f40372i.readByte();
                        this.f40372i.readByte();
                        m43043d0();
                    }
                }
                return bM22409o;
            }
            if (bM22409o != 35) {
                return bM22409o;
            }
            m43031A();
            m43043d0();
        }
    }

    /* JADX INFO: renamed from: N */
    public final String m43036N(C4728h c4728h) throws EOFException, C10889b {
        StringBuilder sb2 = null;
        while (true) {
            long jMo22361B2 = this.f40371h.mo22361B2(c4728h);
            if (jMo22361B2 == -1) {
                throw m43027z("Unterminated string");
            }
            if (this.f40372i.m22409o(jMo22361B2) != 92) {
                if (sb2 == null) {
                    String strMo22367G1 = this.f40372i.mo22367G1(jMo22361B2);
                    this.f40372i.readByte();
                    return strMo22367G1;
                }
                sb2.append(this.f40372i.mo22367G1(jMo22361B2));
                this.f40372i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f40372i.mo22367G1(jMo22361B2));
            this.f40372i.readByte();
            sb2.append(m43040Y());
        }
    }

    /* JADX INFO: renamed from: O */
    public final String m43037O() {
        long jMo22361B2 = this.f40371h.mo22361B2(f40368p);
        return jMo22361B2 != -1 ? this.f40372i.mo22367G1(jMo22361B2) : this.f40372i.mo22381V2();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: Q */
    public final int m43038Q() throws EOFException {
        String str;
        String str2;
        int i10;
        byte bM22409o = this.f40372i.m22409o(0L);
        if (bM22409o == 116 || bM22409o == 84) {
            str = "true";
            str2 = "TRUE";
            i10 = 5;
        } else if (bM22409o == 102 || bM22409o == 70) {
            str = "false";
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM22409o != 110 && bM22409o != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (!this.f40371h.request(i12)) {
                return 0;
            }
            byte bM22409o2 = this.f40372i.m22409o(i11);
            if (bM22409o2 != str.charAt(i11) && bM22409o2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f40371h.request(length + 1) && m43034K(this.f40372i.m22409o(length))) {
            return 0;
        }
        this.f40372i.skip(length);
        this.f40373j = i10;
        return i10;
    }

    /* JADX INFO: renamed from: T */
    public final int m43039T() throws EOFException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f40371h.request(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bM22409o = this.f40372i.m22409o(i11);
            i10 = 0;
            if (bM22409o != 43) {
                if (bM22409o == 69 || bM22409o == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bM22409o != 45) {
                    if (bM22409o != 46) {
                        if (bM22409o < 48 || bM22409o > 57) {
                            if (!m43034K(bM22409o)) {
                                break;
                            }
                            return 0;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bM22409o - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bM22409o - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
        if (c10 == 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
            if (!z11) {
                j11 = -j11;
            }
            this.f40374k = j11;
            this.f40372i.skip(i11);
            this.f40373j = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.f40375l = i11;
        this.f40373j = 17;
        return 17;
    }

    /* JADX INFO: renamed from: Y */
    public final char m43040Y() throws EOFException, C10889b {
        int i10;
        if (!this.f40371h.request(1L)) {
            throw m43027z("Unterminated escape sequence");
        }
        byte b = this.f40372i.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.f40351e) {
                return (char) b;
            }
            throw m43027z("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.f40371h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m43026x());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM22409o = this.f40372i.m22409o(i11);
            char c11 = (char) (c10 << 4);
            if (bM22409o >= 48 && bM22409o <= 57) {
                i10 = bM22409o - 48;
            } else if (bM22409o >= 97 && bM22409o <= 102) {
                i10 = bM22409o - 87;
            } else {
                if (bM22409o < 65 || bM22409o > 70) {
                    throw m43027z("\\u" + this.f40372i.mo22367G1(4L));
                }
                i10 = bM22409o - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f40372i.skip(4L);
        return c10;
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: b */
    public void mo43011b() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 3) {
            m43022r(1);
            this.f40350d[this.f40347a - 1] = 0;
            this.f40373j = 0;
        } else {
            throw new C10888a("Expected BEGIN_ARRAY but was " + mo43021p() + " at path " + m43026x());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m43041b0(C4728h c4728h) throws EOFException, C10889b {
        while (true) {
            long jMo22361B2 = this.f40371h.mo22361B2(c4728h);
            if (jMo22361B2 == -1) {
                throw m43027z("Unterminated string");
            }
            if (this.f40372i.m22409o(jMo22361B2) != 92) {
                this.f40372i.skip(jMo22361B2 + 1);
                return;
            } else {
                this.f40372i.skip(jMo22361B2 + 1);
                m43040Y();
            }
        }
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: c */
    public void mo43012c() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 1) {
            m43022r(3);
            this.f40373j = 0;
            return;
        }
        throw new C10888a("Expected BEGIN_OBJECT but was " + mo43021p() + " at path " + m43026x());
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m43042c0() throws EOFException {
        InterfaceC4726g interfaceC4726g = this.f40371h;
        C4728h c4728h = f40370r;
        long jMo22400i1 = interfaceC4726g.mo22400i1(c4728h);
        boolean z10 = jMo22400i1 != -1;
        C4722e c4722e = this.f40372i;
        c4722e.skip(z10 ? jMo22400i1 + ((long) c4728h.m22450I()) : c4722e.getSize());
        return z10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f40373j = 0;
        this.f40348b[0] = 8;
        this.f40347a = 1;
        this.f40372i.m22384a();
        this.f40371h.close();
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: d */
    public void mo43013d() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E != 4) {
            throw new C10888a("Expected END_ARRAY but was " + mo43021p() + " at path " + m43026x());
        }
        int i10 = this.f40347a;
        this.f40347a = i10 - 1;
        int[] iArr = this.f40350d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f40373j = 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m43043d0() throws EOFException {
        long jMo22361B2 = this.f40371h.mo22361B2(f40369q);
        C4722e c4722e = this.f40372i;
        c4722e.skip(jMo22361B2 != -1 ? jMo22361B2 + 1 : c4722e.getSize());
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: e */
    public void mo43014e() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E != 2) {
            throw new C10888a("Expected END_OBJECT but was " + mo43021p() + " at path " + m43026x());
        }
        int i10 = this.f40347a;
        int i11 = i10 - 1;
        this.f40347a = i11;
        this.f40349c[i11] = null;
        int[] iArr = this.f40350d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f40373j = 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m43044e0() throws EOFException {
        long jMo22361B2 = this.f40371h.mo22361B2(f40368p);
        C4722e c4722e = this.f40372i;
        if (jMo22361B2 == -1) {
            jMo22361B2 = c4722e.getSize();
        }
        c4722e.skip(jMo22361B2);
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: f */
    public boolean mo43015f() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        return (iM43032E == 2 || iM43032E == 4 || iM43032E == 18) ? false : true;
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: g */
    public boolean mo43016g() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 5) {
            this.f40373j = 0;
            int[] iArr = this.f40350d;
            int i10 = this.f40347a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM43032E == 6) {
            this.f40373j = 0;
            int[] iArr2 = this.f40350d;
            int i11 = this.f40347a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new C10888a("Expected a boolean but was " + mo43021p() + " at path " + m43026x());
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: h */
    public double mo43017h() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 16) {
            this.f40373j = 0;
            int[] iArr = this.f40350d;
            int i10 = this.f40347a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f40374k;
        }
        if (iM43032E == 17) {
            this.f40376m = this.f40372i.mo22367G1(this.f40375l);
        } else if (iM43032E == 9) {
            this.f40376m = m43036N(f40367o);
        } else if (iM43032E == 8) {
            this.f40376m = m43036N(f40366n);
        } else if (iM43032E == 10) {
            this.f40376m = m43037O();
        } else if (iM43032E != 11) {
            throw new C10888a("Expected a double but was " + mo43021p() + " at path " + m43026x());
        }
        this.f40373j = 11;
        try {
            double d10 = Double.parseDouble(this.f40376m);
            if (this.f40351e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f40376m = null;
                this.f40373j = 0;
                int[] iArr2 = this.f40350d;
                int i11 = this.f40347a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new C10889b("JSON forbids NaN and infinities: " + d10 + " at path " + m43026x());
        } catch (NumberFormatException unused) {
            throw new C10888a("Expected a double but was " + this.f40376m + " at path " + m43026x());
        }
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: k */
    public int mo43018k() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 16) {
            long j10 = this.f40374k;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f40373j = 0;
                int[] iArr = this.f40350d;
                int i11 = this.f40347a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new C10888a("Expected an int but was " + this.f40374k + " at path " + m43026x());
        }
        if (iM43032E == 17) {
            this.f40376m = this.f40372i.mo22367G1(this.f40375l);
        } else if (iM43032E == 9 || iM43032E == 8) {
            String strM43036N = iM43032E == 9 ? m43036N(f40367o) : m43036N(f40366n);
            this.f40376m = strM43036N;
            try {
                int i12 = Integer.parseInt(strM43036N);
                this.f40373j = 0;
                int[] iArr2 = this.f40350d;
                int i13 = this.f40347a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iM43032E != 11) {
            throw new C10888a("Expected an int but was " + mo43021p() + " at path " + m43026x());
        }
        this.f40373j = 11;
        try {
            double d10 = Double.parseDouble(this.f40376m);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f40376m = null;
                this.f40373j = 0;
                int[] iArr3 = this.f40350d;
                int i15 = this.f40347a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new C10888a("Expected an int but was " + this.f40376m + " at path " + m43026x());
        } catch (NumberFormatException unused2) {
            throw new C10888a("Expected an int but was " + this.f40376m + " at path " + m43026x());
        }
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: m */
    public String mo43019m() throws EOFException, C10889b {
        String strM43036N;
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 14) {
            strM43036N = m43037O();
        } else if (iM43032E == 13) {
            strM43036N = m43036N(f40367o);
        } else if (iM43032E == 12) {
            strM43036N = m43036N(f40366n);
        } else {
            if (iM43032E != 15) {
                throw new C10888a("Expected a name but was " + mo43021p() + " at path " + m43026x());
            }
            strM43036N = this.f40376m;
        }
        this.f40373j = 0;
        this.f40349c[this.f40347a - 1] = strM43036N;
        return strM43036N;
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: n */
    public String mo43020n() throws EOFException, C10889b {
        String strMo22367G1;
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 10) {
            strMo22367G1 = m43037O();
        } else if (iM43032E == 9) {
            strMo22367G1 = m43036N(f40367o);
        } else if (iM43032E == 8) {
            strMo22367G1 = m43036N(f40366n);
        } else if (iM43032E == 11) {
            strMo22367G1 = this.f40376m;
            this.f40376m = null;
        } else if (iM43032E == 16) {
            strMo22367G1 = Long.toString(this.f40374k);
        } else {
            if (iM43032E != 17) {
                throw new C10888a("Expected a string but was " + mo43021p() + " at path " + m43026x());
            }
            strMo22367G1 = this.f40372i.mo22367G1(this.f40375l);
        }
        this.f40373j = 0;
        int[] iArr = this.f40350d;
        int i10 = this.f40347a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strMo22367G1;
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: p */
    public AbstractC10890c.b mo43021p() throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        switch (iM43032E) {
            case 1:
                return AbstractC10890c.b.BEGIN_OBJECT;
            case 2:
                return AbstractC10890c.b.END_OBJECT;
            case 3:
                return AbstractC10890c.b.BEGIN_ARRAY;
            case 4:
                return AbstractC10890c.b.END_ARRAY;
            case 5:
            case 6:
                return AbstractC10890c.b.BOOLEAN;
            case 7:
                return AbstractC10890c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC10890c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC10890c.b.NAME;
            case 16:
            case 17:
                return AbstractC10890c.b.NUMBER;
            case MlKitException.UNSUPPORTED /* 18 */:
                return AbstractC10890c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: s */
    public int mo43023s(AbstractC10890c.a aVar) throws EOFException, C10889b {
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E < 12 || iM43032E > 15) {
            return -1;
        }
        if (iM43032E == 15) {
            return m43033I(this.f40376m, aVar);
        }
        int iMo22370J1 = this.f40371h.mo22370J1(aVar.f40354b);
        if (iMo22370J1 != -1) {
            this.f40373j = 0;
            this.f40349c[this.f40347a - 1] = aVar.f40353a[iMo22370J1];
            return iMo22370J1;
        }
        String str = this.f40349c[this.f40347a - 1];
        String strMo43019m = mo43019m();
        int iM43033I = m43033I(strMo43019m, aVar);
        if (iM43033I == -1) {
            this.f40373j = 15;
            this.f40376m = strMo43019m;
            this.f40349c[this.f40347a - 1] = str;
        }
        return iM43033I;
    }

    public String toString() {
        return "JsonReader(" + this.f40371h + ")";
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: u */
    public void mo43024u() throws EOFException, C10889b {
        if (this.f40352f) {
            throw new C10888a("Cannot skip unexpected " + mo43021p() + " at " + m43026x());
        }
        int iM43032E = this.f40373j;
        if (iM43032E == 0) {
            iM43032E = m43032E();
        }
        if (iM43032E == 14) {
            m43044e0();
        } else if (iM43032E == 13) {
            m43041b0(f40367o);
        } else if (iM43032E == 12) {
            m43041b0(f40366n);
        } else if (iM43032E != 15) {
            throw new C10888a("Expected a name but was " + mo43021p() + " at path " + m43026x());
        }
        this.f40373j = 0;
        this.f40349c[this.f40347a - 1] = "null";
    }

    @Override // p440s7.AbstractC10890c
    /* JADX INFO: renamed from: w */
    public void mo43025w() throws EOFException, C10889b {
        if (this.f40352f) {
            throw new C10888a("Cannot skip unexpected " + mo43021p() + " at " + m43026x());
        }
        int i10 = 0;
        do {
            int iM43032E = this.f40373j;
            if (iM43032E == 0) {
                iM43032E = m43032E();
            }
            if (iM43032E == 3) {
                m43022r(1);
            } else {
                if (iM43032E == 1) {
                    m43022r(3);
                } else if (iM43032E == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new C10888a("Expected a value but was " + mo43021p() + " at path " + m43026x());
                    }
                    this.f40347a--;
                } else if (iM43032E == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new C10888a("Expected a value but was " + mo43021p() + " at path " + m43026x());
                    }
                    this.f40347a--;
                } else if (iM43032E == 14 || iM43032E == 10) {
                    m43044e0();
                } else if (iM43032E == 9 || iM43032E == 13) {
                    m43041b0(f40367o);
                } else if (iM43032E == 8 || iM43032E == 12) {
                    m43041b0(f40366n);
                } else if (iM43032E == 17) {
                    this.f40372i.skip(this.f40375l);
                } else if (iM43032E == 18) {
                    throw new C10888a("Expected a value but was " + mo43021p() + " at path " + m43026x());
                }
                this.f40373j = 0;
            }
            i10++;
            this.f40373j = 0;
        } while (i10 != 0);
        int[] iArr = this.f40350d;
        int i11 = this.f40347a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f40349c[i11 - 1] = "null";
    }
}
