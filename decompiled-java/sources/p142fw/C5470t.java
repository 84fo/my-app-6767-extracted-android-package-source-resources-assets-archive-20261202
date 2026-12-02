package p142fw;

import backtraceio.library.services.BacktraceMetrics;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import cu.C3457a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4730i;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4743o0;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p634zt.C13927a;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7248b0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.CharsKt;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: fw.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u0004\u0018\u00010\u0005*\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0000¢\u0006\u0004\b,\u0010-\"\u0018\u00101\u001a\u00020.*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m29992d2 = {"Lew/b0;", "zipPath", "Lew/k;", "fileSystem", "Lkotlin/Function1;", "Lfw/o;", BuildConfig.FLAVOR, "predicate", "Lew/o0;", "i", "(Lew/b0;Lew/k;Lkotlin/jvm/functions/Function1;)Lew/o0;", BuildConfig.FLAVOR, "entries", BuildConfig.FLAVOR, "e", "(Ljava/util/List;)Ljava/util/Map;", "Lew/g;", "l", "(Lew/g;)Lfw/o;", "Lfw/i;", "o", "(Lew/g;)Lfw/i;", "regularRecord", "t", "(Lew/g;Lfw/i;)Lfw/i;", BuildConfig.FLAVOR, "extraSize", "Lkotlin/Function2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "p", "(Lew/g;ILkotlin/jvm/functions/Function2;)V", "u", "(Lew/g;)V", "centralDirectoryZipEntry", "q", "(Lew/g;Lfw/o;)Lfw/o;", "r", "filetime", "g", "(J)J", InquiryField.DateField.TYPE, "time", "f", "(II)Ljava/lang/Long;", BuildConfig.FLAVOR, "h", "(I)Ljava/lang/String;", "hex", "okio"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5470t {

    /* JADX INFO: renamed from: fw.t$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(((C5465o) t8).getCanonicalPath(), ((C5465o) t10).getCanonicalPath());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Map<C4717b0, C5465o> m24931e(List<C5465o> list) {
        C4717b0 c4717b0M22320e = C4717b0.Companion.m22320e(C4717b0.INSTANCE, "/", false, 1, null);
        Map<C4717b0, C5465o> mapM30122o = C7211k0.m30122o(C13951s.m52708a(c4717b0M22320e, new C5465o(c4717b0M22320e, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (C5465o c5465o : CollectionsKt.m30007F0(list, new a())) {
            if (mapM30122o.put(c5465o.getCanonicalPath(), c5465o) == null) {
                while (true) {
                    C4717b0 c4717b0M22313k = c5465o.getCanonicalPath().m22313k();
                    if (c4717b0M22313k == null) {
                        break;
                    }
                    C5465o c5465o2 = mapM30122o.get(c4717b0M22313k);
                    if (c5465o2 != null) {
                        c5465o2.m24918c().add(c5465o.getCanonicalPath());
                        break;
                    }
                    C5465o c5465o3 = new C5465o(c4717b0M22313k, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapM30122o.put(c4717b0M22313k, c5465o3);
                    c5465o3.m24918c().add(c5465o.getCanonicalPath());
                    c5465o = c5465o3;
                }
            }
        }
        return mapM30122o;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static final Long m24932f(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(C5473w.m24951a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    /* JADX INFO: renamed from: g */
    public static final long m24933g(long j10) {
        return (j10 / ((long) BacktraceMetrics.defaultTimeBetweenRetriesMs)) - 11644473600000L;
    }

    /* JADX INFO: renamed from: h */
    public static final String m24934h(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final C4743o0 m24935i(@NotNull C4717b0 zipPath, @NotNull AbstractC4734k fileSystem, @NotNull Function1<? super C5465o, Boolean> predicate) throws IllegalAccessException, InvocationTargetException {
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Intrinsics.checkNotNullParameter(zipPath, "zipPath");
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        AbstractC4730i abstractC4730iMo22516r = fileSystem.mo22516r(zipPath);
        try {
            long size = abstractC4730iMo22516r.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC4730iMo22516r.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(abstractC4730iMo22516r.m22493m(size));
                try {
                    if (interfaceC4726gM22556c.mo22378P2() == 101010256) {
                        C5459i c5459iM24941o = m24941o(interfaceC4726gM22556c);
                        String strMo22367G1 = interfaceC4726gM22556c.mo22367G1(c5459iM24941o.getCommentByteCount());
                        interfaceC4726gM22556c.close();
                        long j10 = size - ((long) 20);
                        Throwable th5 = null;
                        if (j10 > 0) {
                            InterfaceC4726g interfaceC4726gM22556c2 = C4751v.m22556c(abstractC4730iMo22516r.m22493m(j10));
                            try {
                                if (interfaceC4726gM22556c2.mo22378P2() == 117853008) {
                                    int iMo22378P2 = interfaceC4726gM22556c2.mo22378P2();
                                    long jMo22407m1 = interfaceC4726gM22556c2.mo22407m1();
                                    if (interfaceC4726gM22556c2.mo22378P2() != 1 || iMo22378P2 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC4726g interfaceC4726gM22556c3 = C4751v.m22556c(abstractC4730iMo22516r.m22493m(jMo22407m1));
                                    try {
                                        int iMo22378P3 = interfaceC4726gM22556c3.mo22378P2();
                                        if (iMo22378P3 != 101075792) {
                                            throw new IOException("bad zip: expected " + m24934h(101075792) + " but was " + m24934h(iMo22378P3));
                                        }
                                        c5459iM24941o = m24946t(interfaceC4726gM22556c3, c5459iM24941o);
                                        Unit unit = Unit.f28062a;
                                        if (interfaceC4726gM22556c3 != null) {
                                            try {
                                                interfaceC4726gM22556c3.close();
                                            } catch (Throwable th6) {
                                                th4 = th6;
                                            }
                                        }
                                        th4 = null;
                                        if (th4 != null) {
                                            throw th4;
                                        }
                                    } catch (Throwable th7) {
                                        if (interfaceC4726gM22556c3 != null) {
                                            try {
                                                interfaceC4726gM22556c3.close();
                                                Unit unit2 = Unit.f28062a;
                                            } catch (Throwable th8) {
                                                try {
                                                    C13927a.m52660a(th7, th8);
                                                } catch (Throwable th9) {
                                                    th2 = th9;
                                                    c5459iM24941o = c5459iM24941o;
                                                    if (interfaceC4726gM22556c2 != null) {
                                                        try {
                                                            interfaceC4726gM22556c2.close();
                                                            Unit unit3 = Unit.f28062a;
                                                        } catch (Throwable th10) {
                                                            C13927a.m52660a(th2, th10);
                                                        }
                                                    }
                                                    th3 = th2;
                                                }
                                            }
                                        }
                                        th4 = th7;
                                        c5459iM24941o = c5459iM24941o;
                                    }
                                }
                                Unit unit4 = Unit.f28062a;
                                if (interfaceC4726gM22556c2 != null) {
                                    try {
                                        interfaceC4726gM22556c2.close();
                                    } catch (Throwable th11) {
                                        th3 = th11;
                                    }
                                }
                                th3 = null;
                            } catch (Throwable th12) {
                                th2 = th12;
                            }
                            if (th3 != null) {
                                throw th3;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC4726g interfaceC4726gM22556c4 = C4751v.m22556c(abstractC4730iMo22516r.m22493m(c5459iM24941o.getCentralDirectoryOffset()));
                        try {
                            long entryCount = c5459iM24941o.getEntryCount();
                            for (long j11 = 0; j11 < entryCount; j11++) {
                                C5465o c5465oM24938l = m24938l(interfaceC4726gM22556c4);
                                if (c5465oM24938l.getOffset() >= c5459iM24941o.getCentralDirectoryOffset()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (predicate.invoke(c5465oM24938l).booleanValue()) {
                                    arrayList.add(c5465oM24938l);
                                }
                            }
                            Unit unit5 = Unit.f28062a;
                            if (interfaceC4726gM22556c4 != null) {
                                try {
                                    interfaceC4726gM22556c4.close();
                                } catch (Throwable th13) {
                                    th5 = th13;
                                }
                            }
                        } catch (Throwable th14) {
                            if (interfaceC4726gM22556c4 != null) {
                                try {
                                    interfaceC4726gM22556c4.close();
                                    Unit unit6 = Unit.f28062a;
                                } catch (Throwable th15) {
                                    C13927a.m52660a(th14, th15);
                                }
                            }
                            th5 = th14;
                        }
                        if (th5 != null) {
                            throw th5;
                        }
                        C4743o0 c4743o0 = new C4743o0(zipPath, fileSystem, m24931e(arrayList), strMo22367G1);
                        if (abstractC4730iMo22516r != null) {
                            try {
                                abstractC4730iMo22516r.close();
                                Unit unit7 = Unit.f28062a;
                            } catch (Throwable unused) {
                            }
                        }
                        return c4743o0;
                    }
                    interfaceC4726gM22556c.close();
                    size--;
                } catch (Throwable th16) {
                    interfaceC4726gM22556c.close();
                    throw th16;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th17) {
            if (abstractC4730iMo22516r == null) {
                throw th17;
            }
            try {
                abstractC4730iMo22516r.close();
                Unit unit8 = Unit.f28062a;
                throw th17;
            } catch (Throwable th18) {
                C13927a.m52660a(th17, th18);
                throw th17;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C4743o0 m24936j(C4717b0 c4717b0, AbstractC4734k abstractC4734k, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: fw.p
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C5470t.m24937k((C5465o) obj2));
                }
            };
        }
        return m24935i(c4717b0, abstractC4734k, function1);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m24937k(C5465o it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: l */
    public static final C5465o m24938l(@NotNull final InterfaceC4726g interfaceC4726g) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        int iMo22378P2 = interfaceC4726g.mo22378P2();
        if (iMo22378P2 != 33639248) {
            throw new IOException("bad zip: expected " + m24934h(33639248) + " but was " + m24934h(iMo22378P2));
        }
        interfaceC4726g.skip(4L);
        short sMo22401j1 = interfaceC4726g.mo22401j1();
        int i10 = sMo22401j1 & 65535;
        if ((sMo22401j1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m24934h(i10));
        }
        int iMo22401j1 = interfaceC4726g.mo22401j1() & 65535;
        int iMo22401j2 = interfaceC4726g.mo22401j1() & 65535;
        int iMo22401j3 = interfaceC4726g.mo22401j1() & 65535;
        long jMo22378P2 = ((long) interfaceC4726g.mo22378P2()) & 4294967295L;
        final C7248b0 c7248b0 = new C7248b0();
        c7248b0.f28155a = ((long) interfaceC4726g.mo22378P2()) & 4294967295L;
        final C7248b0 c7248b1 = new C7248b0();
        c7248b1.f28155a = ((long) interfaceC4726g.mo22378P2()) & 4294967295L;
        int iMo22401j4 = interfaceC4726g.mo22401j1() & 65535;
        int iMo22401j5 = interfaceC4726g.mo22401j1() & 65535;
        int iMo22401j6 = interfaceC4726g.mo22401j1() & 65535;
        interfaceC4726g.skip(8L);
        final C7248b0 c7248b2 = new C7248b0();
        c7248b2.f28155a = ((long) interfaceC4726g.mo22378P2()) & 4294967295L;
        String strMo22367G1 = interfaceC4726g.mo22367G1(iMo22401j4);
        if (StringsKt.m30480Z(strMo22367G1, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = c7248b1.f28155a == 4294967295L ? 8 : 0L;
        if (c7248b0.f28155a == 4294967295L) {
            j10 += (long) 8;
        }
        if (c7248b2.f28155a == 4294967295L) {
            j10 += (long) 8;
        }
        final long j11 = j10;
        final C7250c0 c7250c0 = new C7250c0();
        final C7250c0 c7250c1 = new C7250c0();
        final C7250c0 c7250c2 = new C7250c0();
        final C7279y c7279y = new C7279y();
        m24942p(interfaceC4726g, iMo22401j5, new Function2() { // from class: fw.r
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C5470t.m24939m(c7279y, j11, c7248b1, interfaceC4726g, c7248b0, c7248b2, c7250c0, c7250c1, c7250c2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j11 <= 0 || c7279y.f28176a) {
            return new C5465o(C4717b0.Companion.m22320e(C4717b0.INSTANCE, "/", false, 1, null).m22316p(strMo22367G1), C7318x.m30621D(strMo22367G1, "/", false, 2, null), interfaceC4726g.mo22367G1(iMo22401j6), jMo22378P2, c7248b0.f28155a, c7248b1.f28155a, iMo22401j1, c7248b2.f28155a, iMo22401j3, iMo22401j2, (Long) c7250c0.f28156a, (Long) c7250c1.f28156a, (Long) c7250c2.f28156a, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* JADX INFO: renamed from: m */
    public static final Unit m24939m(C7279y c7279y, long j10, C7248b0 c7248b0, final InterfaceC4726g interfaceC4726g, C7248b0 c7248b1, C7248b0 c7248b2, final C7250c0 c7250c0, final C7250c0 c7250c1, final C7250c0 c7250c2, int i10, long j11) throws IOException {
        if (i10 != 1) {
            if (i10 == 10) {
                if (j11 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                interfaceC4726g.skip(4L);
                m24942p(interfaceC4726g, (int) (j11 - 4), new Function2() { // from class: fw.s
                    @Override // p638kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C5470t.m24940n(c7250c0, interfaceC4726g, c7250c1, c7250c2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (c7279y.f28176a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c7279y.f28176a = true;
            if (j11 < j10) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long jMo22407m1 = c7248b0.f28155a;
            if (jMo22407m1 == 4294967295L) {
                jMo22407m1 = interfaceC4726g.mo22407m1();
            }
            c7248b0.f28155a = jMo22407m1;
            c7248b1.f28155a = c7248b1.f28155a == 4294967295L ? interfaceC4726g.mo22407m1() : 0L;
            c7248b2.f28155a = c7248b2.f28155a == 4294967295L ? interfaceC4726g.mo22407m1() : 0L;
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Long] */
    /* JADX INFO: renamed from: n */
    public static final Unit m24940n(C7250c0 c7250c0, InterfaceC4726g interfaceC4726g, C7250c0 c7250c1, C7250c0 c7250c2, int i10, long j10) throws IOException {
        if (i10 == 1) {
            if (c7250c0.f28156a != 0) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j10 != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            c7250c0.f28156a = Long.valueOf(interfaceC4726g.mo22407m1());
            c7250c1.f28156a = Long.valueOf(interfaceC4726g.mo22407m1());
            c7250c2.f28156a = Long.valueOf(interfaceC4726g.mo22407m1());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o */
    public static final C5459i m24941o(InterfaceC4726g interfaceC4726g) throws IOException {
        int iMo22401j1 = interfaceC4726g.mo22401j1() & 65535;
        int iMo22401j2 = interfaceC4726g.mo22401j1() & 65535;
        long jMo22401j1 = interfaceC4726g.mo22401j1() & 65535;
        if (jMo22401j1 != (interfaceC4726g.mo22401j1() & 65535) || iMo22401j1 != 0 || iMo22401j2 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC4726g.skip(4L);
        return new C5459i(jMo22401j1, 4294967295L & ((long) interfaceC4726g.mo22378P2()), interfaceC4726g.mo22401j1() & 65535);
    }

    /* JADX INFO: renamed from: p */
    public static final void m24942p(InterfaceC4726g interfaceC4726g, int i10, Function2<? super Integer, ? super Long, Unit> function2) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iMo22401j1 = interfaceC4726g.mo22401j1() & 65535;
            long jMo22401j1 = ((long) interfaceC4726g.mo22401j1()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jMo22401j1) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC4726g.mo22419w1(jMo22401j1);
            long size = interfaceC4726g.getBufferField().getSize();
            function2.invoke(Integer.valueOf(iMo22401j1), Long.valueOf(jMo22401j1));
            long size2 = (interfaceC4726g.getBufferField().getSize() + jMo22401j1) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iMo22401j1);
            }
            if (size2 > 0) {
                interfaceC4726g.getBufferField().skip(size2);
            }
            j10 = j11 - jMo22401j1;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final C5465o m24943q(@NotNull InterfaceC4726g interfaceC4726g, @NotNull C5465o centralDirectoryZipEntry) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        Intrinsics.checkNotNullParameter(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        C5465o c5465oM24944r = m24944r(interfaceC4726g, centralDirectoryZipEntry);
        Intrinsics.checkNotNull(c5465oM24944r);
        return c5465oM24944r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public static final C5465o m24944r(final InterfaceC4726g interfaceC4726g, C5465o c5465o) throws IOException {
        int iMo22378P2 = interfaceC4726g.mo22378P2();
        if (iMo22378P2 != 67324752) {
            throw new IOException("bad zip: expected " + m24934h(67324752) + " but was " + m24934h(iMo22378P2));
        }
        interfaceC4726g.skip(2L);
        short sMo22401j1 = interfaceC4726g.mo22401j1();
        int i10 = sMo22401j1 & 65535;
        if ((sMo22401j1 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m24934h(i10));
        }
        interfaceC4726g.skip(18L);
        long jMo22401j1 = ((long) interfaceC4726g.mo22401j1()) & 65535;
        int iMo22401j1 = interfaceC4726g.mo22401j1() & 65535;
        interfaceC4726g.skip(jMo22401j1);
        if (c5465o == null) {
            interfaceC4726g.skip(iMo22401j1);
            return null;
        }
        final C7250c0 c7250c0 = new C7250c0();
        final C7250c0 c7250c1 = new C7250c0();
        final C7250c0 c7250c2 = new C7250c0();
        m24942p(interfaceC4726g, iMo22401j1, new Function2() { // from class: fw.q
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C5470t.m24945s(interfaceC4726g, c7250c0, c7250c1, c7250c2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return c5465o.m24916a((Integer) c7250c0.f28156a, (Integer) c7250c1.f28156a, (Integer) c7250c2.f28156a);
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Integer] */
    /* JADX INFO: renamed from: s */
    public static final Unit m24945s(InterfaceC4726g interfaceC4726g, C7250c0 c7250c0, C7250c0 c7250c1, C7250c0 c7250c2, int i10, long j10) throws IOException {
        if (i10 == 21589) {
            if (j10 < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b = interfaceC4726g.readByte();
            boolean z10 = (b & 1) == 1;
            boolean z11 = (b & 2) == 2;
            boolean z12 = (b & 4) == 4;
            long j11 = z10 ? 5L : 1L;
            if (z11) {
                j11 += 4;
            }
            if (z12) {
                j11 += 4;
            }
            if (j10 < j11) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z10) {
                c7250c0.f28156a = Integer.valueOf(interfaceC4726g.mo22378P2());
            }
            if (z11) {
                c7250c1.f28156a = Integer.valueOf(interfaceC4726g.mo22378P2());
            }
            if (z12) {
                c7250c2.f28156a = Integer.valueOf(interfaceC4726g.mo22378P2());
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final C5459i m24946t(InterfaceC4726g interfaceC4726g, C5459i c5459i) throws IOException {
        interfaceC4726g.skip(12L);
        int iMo22378P2 = interfaceC4726g.mo22378P2();
        int iMo22378P3 = interfaceC4726g.mo22378P2();
        long jMo22407m1 = interfaceC4726g.mo22407m1();
        if (jMo22407m1 != interfaceC4726g.mo22407m1() || iMo22378P2 != 0 || iMo22378P3 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC4726g.skip(8L);
        return new C5459i(jMo22407m1, interfaceC4726g.mo22407m1(), c5459i.getCommentByteCount());
    }

    /* JADX INFO: renamed from: u */
    public static final void m24947u(@NotNull InterfaceC4726g interfaceC4726g) throws IOException {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        m24944r(interfaceC4726g, null);
    }
}
