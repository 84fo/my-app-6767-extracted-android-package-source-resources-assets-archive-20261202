package hn;

import com.google.mlkit.common.MlKitException;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;

/* JADX INFO: renamed from: hn.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6241o extends AbstractC6239m {

    /* JADX INFO: renamed from: n */
    public static final C4728h f23776n = C4728h.m22441e("'\\");

    /* JADX INFO: renamed from: o */
    public static final C4728h f23777o = C4728h.m22441e("\"\\");

    /* JADX INFO: renamed from: p */
    public static final C4728h f23778p = C4728h.m22441e("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q */
    public static final C4728h f23779q = C4728h.m22441e("\n\r");

    /* JADX INFO: renamed from: r */
    public static final C4728h f23780r = C4728h.m22441e("*/");

    /* JADX INFO: renamed from: g */
    public final InterfaceC4726g f23781g;

    /* JADX INFO: renamed from: h */
    public final C4722e f23782h;

    /* JADX INFO: renamed from: i */
    public int f23783i;

    /* JADX INFO: renamed from: j */
    public long f23784j;

    /* JADX INFO: renamed from: k */
    public int f23785k;

    /* JADX INFO: renamed from: l */
    public String f23786l;

    /* JADX INFO: renamed from: m */
    public C6244r f23787m;

    public C6241o(InterfaceC4726g interfaceC4726g) {
        this.f23783i = 0;
        if (interfaceC4726g == null) {
            throw new NullPointerException("source == null");
        }
        this.f23781g = interfaceC4726g;
        this.f23782h = interfaceC4726g.getBufferField();
        m26948A(6);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m26980A0() throws EOFException {
        long jMo22361B2 = this.f23781g.mo22361B2(f23779q);
        C4722e c4722e = this.f23782h;
        c4722e.skip(jMo22361B2 != -1 ? jMo22361B2 + 1 : c4722e.getSize());
    }

    /* JADX INFO: renamed from: E0 */
    public final void m26981E0() throws EOFException {
        long jMo22361B2 = this.f23781g.mo22361B2(f23778p);
        C4722e c4722e = this.f23782h;
        if (jMo22361B2 == -1) {
            jMo22361B2 = c4722e.getSize();
        }
        c4722e.skip(jMo22361B2);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: I */
    public int mo26950I(AbstractC6239m.b bVar) throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 < 12 || iM26983c0 > 15) {
            return -1;
        }
        if (iM26983c0 == 15) {
            return m26984d0(this.f23786l, bVar);
        }
        int iMo22370J1 = this.f23781g.mo22370J1(bVar.f23764b);
        if (iMo22370J1 != -1) {
            this.f23783i = 0;
            this.f23758c[this.f23756a - 1] = bVar.f23763a[iMo22370J1];
            return iMo22370J1;
        }
        String str = this.f23758c[this.f23756a - 1];
        String strMo26969o = mo26969o();
        int iM26984d0 = m26984d0(strMo26969o, bVar);
        if (iM26984d0 == -1) {
            this.f23783i = 15;
            this.f23786l = strMo26969o;
            this.f23758c[this.f23756a - 1] = str;
        }
        return iM26984d0;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: K */
    public int mo26951K(AbstractC6239m.b bVar) throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 < 8 || iM26983c0 > 11) {
            return -1;
        }
        if (iM26983c0 == 11) {
            return m26985e0(this.f23786l, bVar);
        }
        int iMo22370J1 = this.f23781g.mo22370J1(bVar.f23764b);
        if (iMo22370J1 != -1) {
            this.f23783i = 0;
            int[] iArr = this.f23759d;
            int i10 = this.f23756a - 1;
            iArr[i10] = iArr[i10] + 1;
            return iMo22370J1;
        }
        String strMo26972s = mo26972s();
        int iM26985e0 = m26985e0(strMo26972s, bVar);
        if (iM26985e0 == -1) {
            this.f23783i = 11;
            this.f23786l = strMo26972s;
            int[] iArr2 = this.f23759d;
            int i11 = this.f23756a - 1;
            iArr2[i11] = iArr2[i11] - 1;
        }
        return iM26985e0;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: O */
    public void mo26954O() throws C6237k, EOFException {
        if (this.f23761f) {
            AbstractC6239m.c cVarMo26973w = mo26973w();
            mo26969o();
            throw new C6236j("Cannot skip unexpected " + cVarMo26973w + " at " + m26974x());
        }
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 14) {
            m26981E0();
        } else if (iM26983c0 == 13) {
            m26993x0(f23777o);
        } else if (iM26983c0 == 12) {
            m26993x0(f23776n);
        } else if (iM26983c0 != 15) {
            throw new C6236j("Expected a name but was " + mo26973w() + " at path " + m26974x());
        }
        this.f23783i = 0;
        this.f23758c[this.f23756a - 1] = "null";
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: Q */
    public void mo26955Q() throws C6237k, EOFException {
        if (this.f23761f) {
            throw new C6236j("Cannot skip unexpected " + mo26973w() + " at " + m26974x());
        }
        int i10 = 0;
        do {
            int iM26983c0 = this.f23783i;
            if (iM26983c0 == 0) {
                iM26983c0 = m26983c0();
            }
            if (iM26983c0 == 3) {
                m26948A(1);
            } else {
                if (iM26983c0 == 1) {
                    m26948A(3);
                } else if (iM26983c0 == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
                    }
                    this.f23756a--;
                } else if (iM26983c0 == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
                    }
                    this.f23756a--;
                } else if (iM26983c0 == 14 || iM26983c0 == 10) {
                    m26981E0();
                } else if (iM26983c0 == 9 || iM26983c0 == 13) {
                    m26993x0(f23777o);
                } else if (iM26983c0 == 8 || iM26983c0 == 12) {
                    m26993x0(f23776n);
                } else if (iM26983c0 == 17) {
                    this.f23782h.skip(this.f23785k);
                } else if (iM26983c0 == 18) {
                    throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
                }
                this.f23783i = 0;
            }
            i10++;
            this.f23783i = 0;
        } while (i10 != 0);
        int[] iArr = this.f23759d;
        int i11 = this.f23756a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f23758c[i11 - 1] = "null";
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: a */
    public void mo26958a() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 3) {
            m26948A(1);
            this.f23759d[this.f23756a - 1] = 0;
            this.f23783i = 0;
        } else {
            throw new C6236j("Expected BEGIN_ARRAY but was " + mo26973w() + " at path " + m26974x());
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: b */
    public void mo26959b() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 1) {
            m26948A(3);
            this.f23783i = 0;
            return;
        }
        throw new C6236j("Expected BEGIN_OBJECT but was " + mo26973w() + " at path " + m26974x());
    }

    /* JADX INFO: renamed from: b0 */
    public final void m26982b0() throws C6237k {
        if (!this.f23760e) {
            throw m26956T("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: c */
    public void mo26960c() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 != 4) {
            throw new C6236j("Expected END_ARRAY but was " + mo26973w() + " at path " + m26974x());
        }
        int i10 = this.f23756a;
        this.f23756a = i10 - 1;
        int[] iArr = this.f23759d;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f23783i = 0;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m26983c0() throws C6237k, EOFException {
        int[] iArr = this.f23757b;
        int i10 = this.f23756a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM26987h0 = m26987h0(true);
            this.f23782h.readByte();
            if (iM26987h0 != 44) {
                if (iM26987h0 != 59) {
                    if (iM26987h0 != 93) {
                        throw m26956T("Unterminated array");
                    }
                    this.f23783i = 4;
                    return 4;
                }
                m26982b0();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM26987h1 = m26987h0(true);
                    this.f23782h.readByte();
                    if (iM26987h1 != 44) {
                        if (iM26987h1 != 59) {
                            if (iM26987h1 != 125) {
                                throw m26956T("Unterminated object");
                            }
                            this.f23783i = 2;
                            return 2;
                        }
                        m26982b0();
                    }
                }
                int iM26987h2 = m26987h0(true);
                if (iM26987h2 == 34) {
                    this.f23782h.readByte();
                    this.f23783i = 13;
                    return 13;
                }
                if (iM26987h2 == 39) {
                    this.f23782h.readByte();
                    m26982b0();
                    this.f23783i = 12;
                    return 12;
                }
                if (iM26987h2 != 125) {
                    m26982b0();
                    if (!m26986f0((char) iM26987h2)) {
                        throw m26956T("Expected name");
                    }
                    this.f23783i = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw m26956T("Expected name");
                }
                this.f23782h.readByte();
                this.f23783i = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM26987h3 = m26987h0(true);
                this.f23782h.readByte();
                if (iM26987h3 != 58) {
                    if (iM26987h3 != 61) {
                        throw m26956T("Expected ':'");
                    }
                    m26982b0();
                    if (this.f23781g.request(1L) && this.f23782h.m22409o(0L) == 62) {
                        this.f23782h.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (m26987h0(false) == -1) {
                    this.f23783i = 18;
                    return 18;
                }
                m26982b0();
            } else {
                if (i11 == 9) {
                    this.f23787m.m27023b();
                    this.f23787m = null;
                    this.f23756a--;
                    return m26983c0();
                }
                if (i11 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iM26987h4 = m26987h0(true);
        if (iM26987h4 == 34) {
            this.f23782h.readByte();
            this.f23783i = 9;
            return 9;
        }
        if (iM26987h4 == 39) {
            m26982b0();
            this.f23782h.readByte();
            this.f23783i = 8;
            return 8;
        }
        if (iM26987h4 != 44 && iM26987h4 != 59) {
            if (iM26987h4 == 91) {
                this.f23782h.readByte();
                this.f23783i = 3;
                return 3;
            }
            if (iM26987h4 != 93) {
                if (iM26987h4 == 123) {
                    this.f23782h.readByte();
                    this.f23783i = 1;
                    return 1;
                }
                int iM26990n0 = m26990n0();
                if (iM26990n0 != 0) {
                    return iM26990n0;
                }
                int iM26991s0 = m26991s0();
                if (iM26991s0 != 0) {
                    return iM26991s0;
                }
                if (!m26986f0(this.f23782h.m22409o(0L))) {
                    throw m26956T("Expected value");
                }
                m26982b0();
                this.f23783i = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f23782h.readByte();
                this.f23783i = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m26956T("Unexpected value");
        }
        m26982b0();
        this.f23783i = 7;
        return 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f23783i = 0;
        this.f23757b[0] = 8;
        this.f23756a = 1;
        this.f23782h.m22384a();
        this.f23781g.close();
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: d */
    public void mo26961d() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 != 2) {
            throw new C6236j("Expected END_OBJECT but was " + mo26973w() + " at path " + m26974x());
        }
        int i10 = this.f23756a;
        int i11 = i10 - 1;
        this.f23756a = i11;
        this.f23758c[i11] = null;
        int[] iArr = this.f23759d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f23783i = 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final int m26984d0(String str, AbstractC6239m.b bVar) {
        int length = bVar.f23763a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(bVar.f23763a[i10])) {
                this.f23783i = 0;
                this.f23758c[this.f23756a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e0 */
    public final int m26985e0(String str, AbstractC6239m.b bVar) {
        int length = bVar.f23763a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(bVar.f23763a[i10])) {
                this.f23783i = 0;
                int[] iArr = this.f23759d;
                int i11 = this.f23756a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
        }
        return -1;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: f */
    public boolean mo26963f() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        return (iM26983c0 == 2 || iM26983c0 == 4 || iM26983c0 == 18) ? false : true;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m26986f0(int i10) throws C6237k {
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
        m26982b0();
        return false;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: h */
    public boolean mo26965h() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 5) {
            this.f23783i = 0;
            int[] iArr = this.f23759d;
            int i10 = this.f23756a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM26983c0 == 6) {
            this.f23783i = 0;
            int[] iArr2 = this.f23759d;
            int i11 = this.f23756a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new C6236j("Expected a boolean but was " + mo26973w() + " at path " + m26974x());
    }

    /* JADX INFO: renamed from: h0 */
    public final int m26987h0(boolean z10) throws C6237k, EOFException {
        byte bM22409o;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f23781g.request(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM22409o = this.f23782h.m22409o(i10);
                if (bM22409o == 10 || bM22409o == 32 || bM22409o == 13 || bM22409o == 9) {
                    i10 = i11;
                }
            }
            this.f23782h.skip(i10);
            if (bM22409o == 47) {
                if (this.f23781g.request(2L)) {
                    m26982b0();
                    byte bM22409o2 = this.f23782h.m22409o(1L);
                    if (bM22409o2 == 42) {
                        this.f23782h.readByte();
                        this.f23782h.readByte();
                        if (!m26994z0()) {
                            throw m26956T("Unterminated comment");
                        }
                    } else if (bM22409o2 == 47) {
                        this.f23782h.readByte();
                        this.f23782h.readByte();
                        m26980A0();
                    }
                }
                return bM22409o;
            }
            if (bM22409o != 35) {
                return bM22409o;
            }
            m26982b0();
            m26980A0();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final String m26988i0(C4728h c4728h) throws C6237k, EOFException {
        StringBuilder sb2 = null;
        while (true) {
            long jMo22361B2 = this.f23781g.mo22361B2(c4728h);
            if (jMo22361B2 == -1) {
                throw m26956T("Unterminated string");
            }
            if (this.f23782h.m22409o(jMo22361B2) != 92) {
                if (sb2 == null) {
                    String strMo22367G1 = this.f23782h.mo22367G1(jMo22361B2);
                    this.f23782h.readByte();
                    return strMo22367G1;
                }
                sb2.append(this.f23782h.mo22367G1(jMo22361B2));
                this.f23782h.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f23782h.mo22367G1(jMo22361B2));
            this.f23782h.readByte();
            sb2.append(m26992w0());
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: k */
    public double mo26966k() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 16) {
            this.f23783i = 0;
            int[] iArr = this.f23759d;
            int i10 = this.f23756a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f23784j;
        }
        if (iM26983c0 == 17) {
            this.f23786l = this.f23782h.mo22367G1(this.f23785k);
        } else if (iM26983c0 == 9) {
            this.f23786l = m26988i0(f23777o);
        } else if (iM26983c0 == 8) {
            this.f23786l = m26988i0(f23776n);
        } else if (iM26983c0 == 10) {
            this.f23786l = m26989k0();
        } else if (iM26983c0 != 11) {
            throw new C6236j("Expected a double but was " + mo26973w() + " at path " + m26974x());
        }
        this.f23783i = 11;
        try {
            double d10 = Double.parseDouble(this.f23786l);
            if (this.f23760e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f23786l = null;
                this.f23783i = 0;
                int[] iArr2 = this.f23759d;
                int i11 = this.f23756a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new C6237k("JSON forbids NaN and infinities: " + d10 + " at path " + m26974x());
        } catch (NumberFormatException unused) {
            throw new C6236j("Expected a double but was " + this.f23786l + " at path " + m26974x());
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final String m26989k0() {
        long jMo22361B2 = this.f23781g.mo22361B2(f23778p);
        return jMo22361B2 != -1 ? this.f23782h.mo22367G1(jMo22361B2) : this.f23782h.mo22381V2();
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: m */
    public int mo26967m() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 16) {
            long j10 = this.f23784j;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f23783i = 0;
                int[] iArr = this.f23759d;
                int i11 = this.f23756a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new C6236j("Expected an int but was " + this.f23784j + " at path " + m26974x());
        }
        if (iM26983c0 == 17) {
            this.f23786l = this.f23782h.mo22367G1(this.f23785k);
        } else if (iM26983c0 == 9 || iM26983c0 == 8) {
            String strM26988i0 = iM26983c0 == 9 ? m26988i0(f23777o) : m26988i0(f23776n);
            this.f23786l = strM26988i0;
            try {
                int i12 = Integer.parseInt(strM26988i0);
                this.f23783i = 0;
                int[] iArr2 = this.f23759d;
                int i13 = this.f23756a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iM26983c0 != 11) {
            throw new C6236j("Expected an int but was " + mo26973w() + " at path " + m26974x());
        }
        this.f23783i = 11;
        try {
            double d10 = Double.parseDouble(this.f23786l);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f23786l = null;
                this.f23783i = 0;
                int[] iArr3 = this.f23759d;
                int i15 = this.f23756a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new C6236j("Expected an int but was " + this.f23786l + " at path " + m26974x());
        } catch (NumberFormatException unused2) {
            throw new C6236j("Expected an int but was " + this.f23786l + " at path " + m26974x());
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: n */
    public long mo26968n() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 16) {
            this.f23783i = 0;
            int[] iArr = this.f23759d;
            int i10 = this.f23756a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f23784j;
        }
        if (iM26983c0 == 17) {
            this.f23786l = this.f23782h.mo22367G1(this.f23785k);
        } else if (iM26983c0 == 9 || iM26983c0 == 8) {
            String strM26988i0 = iM26983c0 == 9 ? m26988i0(f23777o) : m26988i0(f23776n);
            this.f23786l = strM26988i0;
            try {
                long j10 = Long.parseLong(strM26988i0);
                this.f23783i = 0;
                int[] iArr2 = this.f23759d;
                int i11 = this.f23756a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return j10;
            } catch (NumberFormatException unused) {
            }
        } else if (iM26983c0 != 11) {
            throw new C6236j("Expected a long but was " + mo26973w() + " at path " + m26974x());
        }
        this.f23783i = 11;
        try {
            long jLongValueExact = new BigDecimal(this.f23786l).longValueExact();
            this.f23786l = null;
            this.f23783i = 0;
            int[] iArr3 = this.f23759d;
            int i12 = this.f23756a - 1;
            iArr3[i12] = iArr3[i12] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new C6236j("Expected a long but was " + this.f23786l + " at path " + m26974x());
        }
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
    /* JADX INFO: renamed from: n0 */
    public final int m26990n0() throws EOFException {
        String str;
        String str2;
        int i10;
        byte bM22409o = this.f23782h.m22409o(0L);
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
            if (!this.f23781g.request(i12)) {
                return 0;
            }
            byte bM22409o2 = this.f23782h.m22409o(i11);
            if (bM22409o2 != str.charAt(i11) && bM22409o2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
        if (this.f23781g.request(length + 1) && m26986f0(this.f23782h.m22409o(length))) {
            return 0;
        }
        this.f23782h.skip(length);
        this.f23783i = i10;
        return i10;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: o */
    public String mo26969o() throws C6237k, EOFException {
        String strM26988i0;
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 14) {
            strM26988i0 = m26989k0();
        } else if (iM26983c0 == 13) {
            strM26988i0 = m26988i0(f23777o);
        } else if (iM26983c0 == 12) {
            strM26988i0 = m26988i0(f23776n);
        } else {
            if (iM26983c0 != 15) {
                throw new C6236j("Expected a name but was " + mo26973w() + " at path " + m26974x());
            }
            strM26988i0 = this.f23786l;
            this.f23786l = null;
        }
        this.f23783i = 0;
        this.f23758c[this.f23756a - 1] = strM26988i0;
        return strM26988i0;
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: p */
    public <T> T mo26970p() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 7) {
            this.f23783i = 0;
            int[] iArr = this.f23759d;
            int i10 = this.f23756a - 1;
            iArr[i10] = iArr[i10] + 1;
            return null;
        }
        throw new C6236j("Expected null but was " + mo26973w() + " at path " + m26974x());
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: r */
    public InterfaceC4726g mo26971r() throws IOException {
        int i10;
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        C4722e c4722e = new C4722e();
        C4728h c4728h = C6244r.f23803m;
        if (iM26983c0 != 3) {
            if (iM26983c0 == 1) {
                c4722e.mo22363D0("{");
                c4728h = C6244r.f23798h;
            } else {
                if (iM26983c0 == 9) {
                    c4722e.mo22363D0("\"");
                    c4728h = C6244r.f23800j;
                } else if (iM26983c0 == 8) {
                    c4722e.mo22363D0("'");
                    c4728h = C6244r.f23799i;
                } else if (iM26983c0 == 17 || iM26983c0 == 16 || iM26983c0 == 10) {
                    c4722e.mo22363D0(mo26972s());
                } else if (iM26983c0 == 5) {
                    c4722e.mo22363D0("true");
                } else if (iM26983c0 == 6) {
                    c4722e.mo22363D0("false");
                } else if (iM26983c0 == 7) {
                    c4722e.mo22363D0("null");
                } else {
                    if (iM26983c0 != 11) {
                        throw new C6236j("Expected a value but was " + mo26973w() + " at path " + m26974x());
                    }
                    String strMo26972s = mo26972s();
                    AbstractC6246t abstractC6246tM27027r = AbstractC6246t.m27027r(c4722e);
                    try {
                        abstractC6246tM27027r.mo27001Q(strMo26972s);
                        abstractC6246tM27027r.close();
                    } catch (Throwable th2) {
                        if (abstractC6246tM27027r != null) {
                            try {
                                abstractC6246tM27027r.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
                i10 = 0;
            }
            if (this.f23783i != 0) {
                int[] iArr = this.f23759d;
                int i11 = this.f23756a - 1;
                iArr[i11] = iArr[i11] + 1;
                this.f23783i = 0;
            }
            this.f23787m = new C6244r(this.f23781g, c4722e, c4728h, i10);
            m26948A(9);
            return C4751v.m22556c(this.f23787m);
        }
        c4722e.mo22363D0("[");
        c4728h = C6244r.f23798h;
        i10 = 1;
        if (this.f23783i != 0) {
            int[] iArr2 = this.f23759d;
            int i12 = this.f23756a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            this.f23783i = 0;
        }
        this.f23787m = new C6244r(this.f23781g, c4722e, c4728h, i10);
        m26948A(9);
        return C4751v.m22556c(this.f23787m);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: s */
    public String mo26972s() throws C6237k, EOFException {
        String strMo22367G1;
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        if (iM26983c0 == 10) {
            strMo22367G1 = m26989k0();
        } else if (iM26983c0 == 9) {
            strMo22367G1 = m26988i0(f23777o);
        } else if (iM26983c0 == 8) {
            strMo22367G1 = m26988i0(f23776n);
        } else if (iM26983c0 == 11) {
            strMo22367G1 = this.f23786l;
            this.f23786l = null;
        } else if (iM26983c0 == 16) {
            strMo22367G1 = Long.toString(this.f23784j);
        } else {
            if (iM26983c0 != 17) {
                throw new C6236j("Expected a string but was " + mo26973w() + " at path " + m26974x());
            }
            strMo22367G1 = this.f23782h.mo22367G1(this.f23785k);
        }
        this.f23783i = 0;
        int[] iArr = this.f23759d;
        int i10 = this.f23756a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strMo22367G1;
    }

    /* JADX INFO: renamed from: s0 */
    public final int m26991s0() throws EOFException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f23781g.request(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bM22409o = this.f23782h.m22409o(i11);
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
                            if (!m26986f0(bM22409o)) {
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
            this.f23784j = j11;
            this.f23782h.skip(i11);
            this.f23783i = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.f23785k = i11;
        this.f23783i = 17;
        return 17;
    }

    public String toString() {
        return "JsonReader(" + this.f23781g + ")";
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: w */
    public AbstractC6239m.c mo26973w() throws C6237k, EOFException {
        int iM26983c0 = this.f23783i;
        if (iM26983c0 == 0) {
            iM26983c0 = m26983c0();
        }
        switch (iM26983c0) {
            case 1:
                return AbstractC6239m.c.BEGIN_OBJECT;
            case 2:
                return AbstractC6239m.c.END_OBJECT;
            case 3:
                return AbstractC6239m.c.BEGIN_ARRAY;
            case 4:
                return AbstractC6239m.c.END_ARRAY;
            case 5:
            case 6:
                return AbstractC6239m.c.BOOLEAN;
            case 7:
                return AbstractC6239m.c.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC6239m.c.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC6239m.c.NAME;
            case 16:
            case 17:
                return AbstractC6239m.c.NUMBER;
            case MlKitException.UNSUPPORTED /* 18 */:
                return AbstractC6239m.c.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final char m26992w0() throws C6237k, EOFException {
        int i10;
        if (!this.f23781g.request(1L)) {
            throw m26956T("Unterminated escape sequence");
        }
        byte b = this.f23782h.readByte();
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
            if (this.f23760e) {
                return (char) b;
            }
            throw m26956T("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.f23781g.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m26974x());
        }
        char c10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte bM22409o = this.f23782h.m22409o(i11);
            char c11 = (char) (c10 << 4);
            if (bM22409o >= 48 && bM22409o <= 57) {
                i10 = bM22409o - 48;
            } else if (bM22409o >= 97 && bM22409o <= 102) {
                i10 = bM22409o - 87;
            } else {
                if (bM22409o < 65 || bM22409o > 70) {
                    throw m26956T("\\u" + this.f23782h.mo22367G1(4L));
                }
                i10 = bM22409o - 55;
            }
            c10 = (char) (c11 + i10);
        }
        this.f23782h.skip(4L);
        return c10;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m26993x0(C4728h c4728h) throws C6237k, EOFException {
        while (true) {
            long jMo22361B2 = this.f23781g.mo22361B2(c4728h);
            if (jMo22361B2 == -1) {
                throw m26956T("Unterminated string");
            }
            if (this.f23782h.m22409o(jMo22361B2) != 92) {
                this.f23782h.skip(jMo22361B2 + 1);
                return;
            } else {
                this.f23782h.skip(jMo22361B2 + 1);
                m26992w0();
            }
        }
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: y */
    public AbstractC6239m mo26975y() {
        return new C6241o(this);
    }

    @Override // hn.AbstractC6239m
    /* JADX INFO: renamed from: z */
    public void mo26976z() {
        if (mo26963f()) {
            this.f23786l = mo26969o();
            this.f23783i = 11;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m26994z0() throws EOFException {
        InterfaceC4726g interfaceC4726g = this.f23781g;
        C4728h c4728h = f23780r;
        long jMo22400i1 = interfaceC4726g.mo22400i1(c4728h);
        boolean z10 = jMo22400i1 != -1;
        C4722e c4722e = this.f23782h;
        c4722e.skip(z10 ? jMo22400i1 + ((long) c4728h.m22450I()) : c4722e.getSize());
        return z10;
    }

    public C6241o(C6241o c6241o) {
        super(c6241o);
        this.f23783i = 0;
        InterfaceC4726g interfaceC4726gPeek = c6241o.f23781g.peek();
        this.f23781g = interfaceC4726gPeek;
        this.f23782h = interfaceC4726gPeek.getBufferField();
        this.f23783i = c6241o.f23783i;
        this.f23784j = c6241o.f23784j;
        this.f23785k = c6241o.f23785k;
        this.f23786l = c6241o.f23786l;
        try {
            interfaceC4726gPeek.mo22419w1(c6241o.f23782h.getSize());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
