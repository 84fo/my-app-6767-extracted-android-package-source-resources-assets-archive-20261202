package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1908e7 extends AbstractC2025kb implements InterfaceC2190tc {
    private static final C1908e7 zzat;
    private int zzA;
    private boolean zzD;
    private int zzG;
    private int zzH;
    private int zzI;
    private long zzK;
    private long zzL;
    private int zzO;
    private C1965h7 zzQ;
    private long zzS;
    private long zzT;
    private int zzW;
    private boolean zzX;
    private boolean zzZ;
    private C2274y6 zzaa;
    private long zzae;
    private boolean zzaf;
    private boolean zzah;
    private int zzaj;
    private C1907e6 zzal;
    private int zzam;
    private C1831a6 zzan;
    private C2185t7 zzap;
    private long zzaq;
    private C2094o6 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private int zzq;
    private long zzu;
    private long zzv;
    private boolean zzx;
    private long zzz;
    private InterfaceC2189tb zzf = AbstractC2025kb.m10775z();
    private InterfaceC2189tb zzg = AbstractC2025kb.m10775z();
    private String zzm = BuildConfig.FLAVOR;
    private String zzn = BuildConfig.FLAVOR;
    private String zzo = BuildConfig.FLAVOR;
    private String zzp = BuildConfig.FLAVOR;
    private String zzr = BuildConfig.FLAVOR;
    private String zzs = BuildConfig.FLAVOR;
    private String zzt = BuildConfig.FLAVOR;
    private String zzw = BuildConfig.FLAVOR;
    private String zzy = BuildConfig.FLAVOR;
    private String zzB = BuildConfig.FLAVOR;
    private String zzC = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzE = AbstractC2025kb.m10775z();
    private String zzF = BuildConfig.FLAVOR;
    private String zzJ = BuildConfig.FLAVOR;
    private String zzM = BuildConfig.FLAVOR;
    private String zzN = BuildConfig.FLAVOR;
    private String zzP = BuildConfig.FLAVOR;
    private InterfaceC2153rb zzR = AbstractC2025kb.m10772w();
    private String zzU = BuildConfig.FLAVOR;
    private String zzV = BuildConfig.FLAVOR;
    private String zzY = BuildConfig.FLAVOR;
    private String zzab = BuildConfig.FLAVOR;
    private InterfaceC2189tb zzac = AbstractC2025kb.m10775z();
    private String zzad = BuildConfig.FLAVOR;
    private String zzag = BuildConfig.FLAVOR;
    private String zzai = BuildConfig.FLAVOR;
    private String zzak = BuildConfig.FLAVOR;
    private String zzao = BuildConfig.FLAVOR;
    private String zzar = BuildConfig.FLAVOR;

    static {
        C1908e7 c1908e7 = new C1908e7();
        zzat = c1908e7;
        AbstractC2025kb.m10769t(C1908e7.class, c1908e7);
    }

    /* JADX INFO: renamed from: m0 */
    public static C1889d7 m10348m0() {
        return (C1889d7) zzat.m10787p();
    }

    /* JADX INFO: renamed from: n0 */
    public static C1889d7 m10349n0(C1908e7 c1908e7) {
        C1950gb c1950gbM10787p = zzat.m10787p();
        c1950gbM10787p.m10621x(c1908e7);
        return (C1889d7) c1950gbM10787p;
    }

    /* JADX INFO: renamed from: A0 */
    public final /* synthetic */ void m10350A0(long j10) {
        this.zzb |= 4;
        this.zzi = j10;
    }

    /* JADX INFO: renamed from: A1 */
    public final /* synthetic */ void m10351A1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    /* JADX INFO: renamed from: A2 */
    public final boolean m10352A2() {
        return (this.zzb & 32) != 0;
    }

    /* JADX INFO: renamed from: B0 */
    public final /* synthetic */ void m10353B0(long j10) {
        this.zzb |= 8;
        this.zzj = j10;
    }

    /* JADX INFO: renamed from: B1 */
    public final /* synthetic */ void m10354B1(int i10) {
        this.zzd |= 1048576;
        this.zzaj = i10;
    }

    /* JADX INFO: renamed from: B2 */
    public final long m10355B2() {
        return this.zzl;
    }

    /* JADX INFO: renamed from: C0 */
    public final /* synthetic */ void m10356C0(long j10) {
        this.zzb |= 16;
        this.zzk = j10;
    }

    /* JADX INFO: renamed from: C1 */
    public final /* synthetic */ void m10357C1(C1907e6 c1907e6) {
        c1907e6.getClass();
        this.zzal = c1907e6;
        this.zzd |= 4194304;
    }

    /* JADX INFO: renamed from: C2 */
    public final String m10358C2() {
        return this.zzm;
    }

    /* JADX INFO: renamed from: D0 */
    public final /* synthetic */ void m10359D0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    /* JADX INFO: renamed from: D1 */
    public final /* synthetic */ void m10360D1(int i10) {
        this.zzd |= 8388608;
        this.zzam = i10;
    }

    /* JADX INFO: renamed from: D2 */
    public final String m10361D2() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2025kb
    /* JADX INFO: renamed from: E */
    public final Object mo9963E(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return AbstractC2025kb.m10770u(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", C2166s6.class, "zzg", C2221v7.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", C1945g6.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", C2219v5.f8942a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i11 == 3) {
            return new C1908e7();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new C1889d7(bArr);
        }
        if (i11 == 5) {
            return zzat;
        }
        throw null;
    }

    /* JADX INFO: renamed from: E0 */
    public final /* synthetic */ void m10362E0(long j10) {
        this.zzb |= 32;
        this.zzl = j10;
    }

    /* JADX INFO: renamed from: E1 */
    public final /* synthetic */ void m10363E1(C1831a6 c1831a6) {
        c1831a6.getClass();
        this.zzan = c1831a6;
        this.zzd |= 16777216;
    }

    /* JADX INFO: renamed from: E2 */
    public final String m10364E2() {
        return this.zzo;
    }

    /* JADX INFO: renamed from: F */
    public final String m10365F() {
        return this.zzs;
    }

    /* JADX INFO: renamed from: F0 */
    public final /* synthetic */ void m10366F0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    /* JADX INFO: renamed from: F1 */
    public final /* synthetic */ void m10367F1(C2185t7 c2185t7) {
        this.zzap = c2185t7;
        this.zzd |= 67108864;
    }

    /* JADX INFO: renamed from: F2 */
    public final String m10368F2() {
        return this.zzp;
    }

    /* JADX INFO: renamed from: G */
    public final String m10369G() {
        return this.zzt;
    }

    /* JADX INFO: renamed from: G0 */
    public final /* synthetic */ void m10370G0(String str) {
        this.zzb |= 64;
        this.zzm = "android";
    }

    /* JADX INFO: renamed from: G1 */
    public final /* synthetic */ void m10371G1(long j10) {
        this.zzd |= 134217728;
        this.zzaq = j10;
    }

    /* JADX INFO: renamed from: G2 */
    public final boolean m10372G2() {
        return (this.zzb & Barcode.FORMAT_UPC_E) != 0;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m10373H() {
        return (this.zzb & 16384) != 0;
    }

    /* JADX INFO: renamed from: H0 */
    public final /* synthetic */ void m10374H0(String str) {
        str.getClass();
        this.zzb |= Barcode.FORMAT_ITF;
        this.zzn = str;
    }

    /* JADX INFO: renamed from: H1 */
    public final /* synthetic */ void m10375H1(String str) {
        this.zzd |= 268435456;
        this.zzar = BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: H2 */
    public final int m10376H2() {
        return this.zzq;
    }

    /* JADX INFO: renamed from: I */
    public final long m10377I() {
        return this.zzu;
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m10378I0() {
        return (this.zzd & 2) != 0;
    }

    /* JADX INFO: renamed from: I1 */
    public final /* synthetic */ void m10379I1(C2094o6 c2094o6) {
        c2094o6.getClass();
        this.zzas = c2094o6;
        this.zzd |= 536870912;
    }

    /* JADX INFO: renamed from: I2 */
    public final String m10380I2() {
        return this.zzr;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m10381J() {
        return (this.zzb & 32768) != 0;
    }

    /* JADX INFO: renamed from: J0 */
    public final int m10382J0() {
        return this.zzO;
    }

    /* JADX INFO: renamed from: J1 */
    public final /* synthetic */ void m10383J1(String str) {
        str.getClass();
        this.zzb |= Barcode.FORMAT_QR_CODE;
        this.zzo = str;
    }

    /* JADX INFO: renamed from: K */
    public final long m10384K() {
        return this.zzv;
    }

    /* JADX INFO: renamed from: K0 */
    public final boolean m10385K0() {
        return (this.zzd & 16) != 0;
    }

    /* JADX INFO: renamed from: K1 */
    public final /* synthetic */ void m10386K1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    /* JADX INFO: renamed from: L */
    public final String m10387L() {
        return this.zzw;
    }

    /* JADX INFO: renamed from: L0 */
    public final long m10388L0() {
        return this.zzS;
    }

    /* JADX INFO: renamed from: L1 */
    public final /* synthetic */ void m10389L1(String str) {
        str.getClass();
        this.zzb |= Barcode.FORMAT_UPC_A;
        this.zzp = str;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m10390M() {
        return (this.zzb & 131072) != 0;
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m10391M0() {
        return (this.zzd & Barcode.FORMAT_ITF) != 0;
    }

    /* JADX INFO: renamed from: M1 */
    public final /* synthetic */ void m10392M1(int i10) {
        this.zzb |= Barcode.FORMAT_UPC_E;
        this.zzq = i10;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m10393N() {
        return this.zzx;
    }

    /* JADX INFO: renamed from: N0 */
    public final String m10394N0() {
        return this.zzV;
    }

    /* JADX INFO: renamed from: N1 */
    public final /* synthetic */ void m10395N1(String str) {
        str.getClass();
        this.zzb |= Barcode.FORMAT_PDF417;
        this.zzr = str;
    }

    /* JADX INFO: renamed from: O */
    public final String m10396O() {
        return this.zzy;
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m10397O0() {
        return (this.zzd & 8192) != 0;
    }

    /* JADX INFO: renamed from: O1 */
    public final /* synthetic */ void m10398O1(String str) {
        str.getClass();
        this.zzb |= Barcode.FORMAT_AZTEC;
        this.zzs = str;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m10399P() {
        return (this.zzb & 524288) != 0;
    }

    /* JADX INFO: renamed from: P0 */
    public final String m10400P0() {
        return this.zzab;
    }

    /* JADX INFO: renamed from: P1 */
    public final /* synthetic */ void m10401P1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    /* JADX INFO: renamed from: Q0 */
    public final boolean m10402Q0() {
        return (this.zzd & 32768) != 0;
    }

    /* JADX INFO: renamed from: Q1 */
    public final /* synthetic */ void m10403Q1(long j10) {
        this.zzb |= 16384;
        this.zzu = j10;
    }

    /* JADX INFO: renamed from: R */
    public final long m10404R() {
        return this.zzz;
    }

    /* JADX INFO: renamed from: R0 */
    public final long m10405R0() {
        return this.zzae;
    }

    /* JADX INFO: renamed from: R1 */
    public final /* synthetic */ void m10406R1(long j10) {
        this.zzb |= 32768;
        this.zzv = 133005L;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m10407S() {
        return (this.zzb & 1048576) != 0;
    }

    /* JADX INFO: renamed from: S0 */
    public final boolean m10408S0() {
        return this.zzaf;
    }

    /* JADX INFO: renamed from: S1 */
    public final /* synthetic */ void m10409S1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzw = str;
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m10410T0() {
        return (this.zzd & 131072) != 0;
    }

    /* JADX INFO: renamed from: T1 */
    public final /* synthetic */ void m10411T1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    /* JADX INFO: renamed from: U */
    public final int m10412U() {
        return this.zzA;
    }

    /* JADX INFO: renamed from: U0 */
    public final String m10413U0() {
        return this.zzag;
    }

    /* JADX INFO: renamed from: U1 */
    public final /* synthetic */ void m10414U1(boolean z10) {
        this.zzb |= 131072;
        this.zzx = z10;
    }

    /* JADX INFO: renamed from: V */
    public final String m10415V() {
        return this.zzB;
    }

    /* JADX INFO: renamed from: V0 */
    public final boolean m10416V0() {
        return (this.zzd & 262144) != 0;
    }

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ void m10417V1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    /* JADX INFO: renamed from: W */
    public final String m10418W() {
        return this.zzC;
    }

    /* JADX INFO: renamed from: W0 */
    public final boolean m10419W0() {
        return this.zzah;
    }

    /* JADX INFO: renamed from: W1 */
    public final /* synthetic */ void m10420W1(String str) {
        str.getClass();
        this.zzb |= 262144;
        this.zzy = str;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m10421X() {
        return (this.zzb & 8388608) != 0;
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m10422X0() {
        return (this.zzd & 524288) != 0;
    }

    /* JADX INFO: renamed from: X1 */
    public final /* synthetic */ void m10423X1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m10424Y() {
        return this.zzD;
    }

    /* JADX INFO: renamed from: Y0 */
    public final String m10425Y0() {
        return this.zzai;
    }

    /* JADX INFO: renamed from: Y1 */
    public final /* synthetic */ void m10426Y1(long j10) {
        this.zzb |= 524288;
        this.zzz = j10;
    }

    /* JADX INFO: renamed from: Z */
    public final List m10427Z() {
        return this.zzE;
    }

    /* JADX INFO: renamed from: Z0 */
    public final int m10428Z0() {
        return this.zzaj;
    }

    /* JADX INFO: renamed from: Z1 */
    public final /* synthetic */ void m10429Z1(int i10) {
        this.zzb |= 1048576;
        this.zzA = i10;
    }

    /* JADX INFO: renamed from: a0 */
    public final String m10430a0() {
        return this.zzF;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m10431a1() {
        return (this.zzd & 4194304) != 0;
    }

    /* JADX INFO: renamed from: a2 */
    public final /* synthetic */ void m10432a2(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m10433b0() {
        return (this.zzb & 33554432) != 0;
    }

    /* JADX INFO: renamed from: b1 */
    public final C1907e6 m10434b1() {
        C1907e6 c1907e6 = this.zzal;
        return c1907e6 == null ? C1907e6.m10331N() : c1907e6;
    }

    /* JADX INFO: renamed from: b2 */
    public final /* synthetic */ void m10435b2() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m10436c0() {
        return this.zzG;
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m10437c1() {
        return (this.zzd & 8388608) != 0;
    }

    /* JADX INFO: renamed from: c2 */
    public final /* synthetic */ void m10438c2(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzC = str;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m10439d0() {
        return (this.zzb & 536870912) != 0;
    }

    /* JADX INFO: renamed from: d1 */
    public final int m10440d1() {
        return this.zzam;
    }

    /* JADX INFO: renamed from: d2 */
    public final /* synthetic */ void m10441d2(boolean z10) {
        this.zzb |= 8388608;
        this.zzD = z10;
    }

    /* JADX INFO: renamed from: e0 */
    public final long m10442e0() {
        return this.zzK;
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m10443e1() {
        return (this.zzd & 16777216) != 0;
    }

    /* JADX INFO: renamed from: e2 */
    public final /* synthetic */ void m10444e2(Iterable iterable) {
        InterfaceC2189tb interfaceC2189tb = this.zzE;
        if (!interfaceC2189tb.zza()) {
            this.zzE = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzE);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m10445f0() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: f1 */
    public final C1831a6 m10446f1() {
        C1831a6 c1831a6 = this.zzan;
        return c1831a6 == null ? C1831a6.m9962i0() : c1831a6;
    }

    /* JADX INFO: renamed from: f2 */
    public final /* synthetic */ void m10447f2() {
        this.zzE = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: g0 */
    public final String m10448g0() {
        return this.zzM;
    }

    /* JADX INFO: renamed from: g1 */
    public final boolean m10449g1() {
        return (this.zzd & 67108864) != 0;
    }

    /* JADX INFO: renamed from: g2 */
    public final /* synthetic */ void m10450g2(String str) {
        str.getClass();
        this.zzb |= 16777216;
        this.zzF = str;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m10451h0() {
        return (this.zzb & 1) != 0;
    }

    /* JADX INFO: renamed from: h1 */
    public final C2185t7 m10452h1() {
        C2185t7 c2185t7 = this.zzap;
        return c2185t7 == null ? C2185t7.m11201H() : c2185t7;
    }

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ void m10453h2(int i10) {
        this.zzb |= 33554432;
        this.zzG = i10;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m10454i0() {
        return (this.zzd & 134217728) != 0;
    }

    /* JADX INFO: renamed from: i1 */
    public final int m10455i1() {
        return this.zze;
    }

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ void m10456i2() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    /* JADX INFO: renamed from: j0 */
    public final long m10457j0() {
        return this.zzaq;
    }

    /* JADX INFO: renamed from: j1 */
    public final /* synthetic */ void m10458j1(long j10) {
        this.zzb |= 536870912;
        this.zzK = j10;
    }

    /* JADX INFO: renamed from: j2 */
    public final List m10459j2() {
        return this.zzf;
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m10460k0() {
        return (this.zzd & 536870912) != 0;
    }

    /* JADX INFO: renamed from: k1 */
    public final /* synthetic */ void m10461k1(String str) {
        str.getClass();
        this.zzb |= Integer.MIN_VALUE;
        this.zzM = str;
    }

    /* JADX INFO: renamed from: l0 */
    public final C2094o6 m10462l0() {
        C2094o6 c2094o6 = this.zzas;
        return c2094o6 == null ? C2094o6.m11027H() : c2094o6;
    }

    /* JADX INFO: renamed from: l1 */
    public final /* synthetic */ void m10463l1() {
        this.zzb &= Integer.MAX_VALUE;
        this.zzM = zzat.zzM;
    }

    /* JADX INFO: renamed from: l2 */
    public final void m10464l2() {
        InterfaceC2189tb interfaceC2189tb = this.zzf;
        if (interfaceC2189tb.zza()) {
            return;
        }
        this.zzf = AbstractC2025kb.m10765B(interfaceC2189tb);
    }

    /* JADX INFO: renamed from: m1 */
    public final /* synthetic */ void m10465m1(int i10) {
        this.zzd |= 2;
        this.zzO = i10;
    }

    /* JADX INFO: renamed from: m2 */
    public final void m10466m2() {
        InterfaceC2189tb interfaceC2189tb = this.zzg;
        if (interfaceC2189tb.zza()) {
            return;
        }
        this.zzg = AbstractC2025kb.m10765B(interfaceC2189tb);
    }

    /* JADX INFO: renamed from: n1 */
    public final /* synthetic */ void m10467n1(C1965h7 c1965h7) {
        c1965h7.getClass();
        this.zzQ = c1965h7;
        this.zzd |= 8;
    }

    /* JADX INFO: renamed from: n2 */
    public final int m10468n2() {
        return this.zzf.size();
    }

    /* JADX INFO: renamed from: o0 */
    public final /* synthetic */ void m10469o0(int i10) {
        this.zzb |= 1;
        this.zze = 1;
    }

    /* JADX INFO: renamed from: o1 */
    public final /* synthetic */ void m10470o1(Iterable iterable) {
        InterfaceC2153rb interfaceC2153rb = this.zzR;
        if (!interfaceC2153rb.zza()) {
            int size = interfaceC2153rb.size();
            this.zzR = interfaceC2153rb.mo10071y(size + size);
        }
        AbstractC2223v9.m11294h(iterable, this.zzR);
    }

    /* JADX INFO: renamed from: o2 */
    public final C2166s6 m10471o2(int i10) {
        return (C2166s6) this.zzf.get(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public final /* synthetic */ void m10472p0(int i10, C2166s6 c2166s6) {
        c2166s6.getClass();
        m10464l2();
        this.zzf.set(i10, c2166s6);
    }

    /* JADX INFO: renamed from: p1 */
    public final /* synthetic */ void m10473p1(long j10) {
        this.zzd |= 16;
        this.zzS = j10;
    }

    /* JADX INFO: renamed from: p2 */
    public final List m10474p2() {
        return this.zzg;
    }

    /* JADX INFO: renamed from: q0 */
    public final /* synthetic */ void m10475q0(C2166s6 c2166s6) {
        c2166s6.getClass();
        m10464l2();
        this.zzf.add(c2166s6);
    }

    /* JADX INFO: renamed from: q1 */
    public final /* synthetic */ void m10476q1(long j10) {
        this.zzd |= 32;
        this.zzT = j10;
    }

    /* JADX INFO: renamed from: q2 */
    public final int m10477q2() {
        return this.zzg.size();
    }

    /* JADX INFO: renamed from: r0 */
    public final /* synthetic */ void m10478r0(Iterable iterable) {
        m10464l2();
        AbstractC2223v9.m11294h(iterable, this.zzf);
    }

    /* JADX INFO: renamed from: r1 */
    public final /* synthetic */ void m10479r1(String str) {
        this.zzd |= Barcode.FORMAT_ITF;
        this.zzV = str;
    }

    /* JADX INFO: renamed from: r2 */
    public final C2221v7 m10480r2(int i10) {
        return (C2221v7) this.zzg.get(i10);
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m10481s0() {
        this.zzf = AbstractC2025kb.m10775z();
    }

    /* JADX INFO: renamed from: s1 */
    public final /* synthetic */ void m10482s1(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    /* JADX INFO: renamed from: s2 */
    public final boolean m10483s2() {
        return (this.zzb & 2) != 0;
    }

    /* JADX INFO: renamed from: t0 */
    public final /* synthetic */ void m10484t0(int i10) {
        m10464l2();
        this.zzf.remove(i10);
    }

    /* JADX INFO: renamed from: t1 */
    public final /* synthetic */ void m10485t1() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    /* JADX INFO: renamed from: t2 */
    public final long m10486t2() {
        return this.zzh;
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m10487u0(int i10, C2221v7 c2221v7) {
        c2221v7.getClass();
        m10466m2();
        this.zzg.set(i10, c2221v7);
    }

    /* JADX INFO: renamed from: u1 */
    public final /* synthetic */ void m10488u1(Iterable iterable) {
        InterfaceC2189tb interfaceC2189tb = this.zzac;
        if (!interfaceC2189tb.zza()) {
            this.zzac = AbstractC2025kb.m10765B(interfaceC2189tb);
        }
        AbstractC2223v9.m11294h(iterable, this.zzac);
    }

    /* JADX INFO: renamed from: u2 */
    public final boolean m10489u2() {
        return (this.zzb & 4) != 0;
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m10490v0(C2221v7 c2221v7) {
        c2221v7.getClass();
        m10466m2();
        this.zzg.add(c2221v7);
    }

    /* JADX INFO: renamed from: v1 */
    public final /* synthetic */ void m10491v1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    /* JADX INFO: renamed from: v2 */
    public final long m10492v2() {
        return this.zzi;
    }

    /* JADX INFO: renamed from: w0 */
    public final /* synthetic */ void m10493w0(Iterable iterable) {
        m10466m2();
        AbstractC2223v9.m11294h(iterable, this.zzg);
    }

    /* JADX INFO: renamed from: w1 */
    public final /* synthetic */ void m10494w1(long j10) {
        this.zzd |= 32768;
        this.zzae = j10;
    }

    /* JADX INFO: renamed from: w2 */
    public final boolean m10495w2() {
        return (this.zzb & 8) != 0;
    }

    /* JADX INFO: renamed from: x0 */
    public final /* synthetic */ void m10496x0(int i10) {
        m10466m2();
        this.zzg.remove(i10);
    }

    /* JADX INFO: renamed from: x1 */
    public final /* synthetic */ void m10497x1(boolean z10) {
        this.zzd |= 65536;
        this.zzaf = z10;
    }

    /* JADX INFO: renamed from: x2 */
    public final long m10498x2() {
        return this.zzj;
    }

    /* JADX INFO: renamed from: y0 */
    public final /* synthetic */ void m10499y0(long j10) {
        this.zzb |= 2;
        this.zzh = j10;
    }

    /* JADX INFO: renamed from: y1 */
    public final /* synthetic */ void m10500y1(String str) {
        this.zzd |= 131072;
        this.zzag = str;
    }

    /* JADX INFO: renamed from: y2 */
    public final boolean m10501y2() {
        return (this.zzb & 16) != 0;
    }

    /* JADX INFO: renamed from: z0 */
    public final /* synthetic */ void m10502z0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    /* JADX INFO: renamed from: z1 */
    public final /* synthetic */ void m10503z1(boolean z10) {
        this.zzd |= 262144;
        this.zzah = z10;
    }

    /* JADX INFO: renamed from: z2 */
    public final long m10504z2() {
        return this.zzk;
    }
}
