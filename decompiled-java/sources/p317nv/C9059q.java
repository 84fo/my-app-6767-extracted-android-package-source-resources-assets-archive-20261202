package p317nv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import mv.AbstractC8416s;
import mv.C8393d0;
import mv.C8401h0;
import mv.C8414q;
import mv.C8422y;
import mv.C8423z;
import mv.InterfaceC8394e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p490uv.C11923d;
import p638kotlin.Metadata;
import p638kotlin.collections.AbstractC7199e0;
import p638kotlin.collections.C7212l;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.ranges.IntRange;
import p638kotlin.text.Charsets;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: nv.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0094\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\t\u001a\u00020\u0000*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a+\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0014\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010 \u001a\u00020\u001f*\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0000¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d*\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\u00020\u0002*\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010)\u001a\u00020(*\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u001a#\u0010-\u001a\u00020\u0002*\u00020+2\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0018H\u0000¢\u0006\u0004\b-\u0010.\u001a#\u00100\u001a\u00020\u0002*\u00020+2\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u0018H\u0000¢\u0006\u0004\b0\u0010.\u001a\u001b\u00103\u001a\u00020\u0002*\u0002012\u0006\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b3\u00104\u001a\u0013\u00106\u001a\u00020\u0016*\u000205H\u0000¢\u0006\u0004\b6\u00107\u001a%\u00109\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\u0004\b\u0000\u00108*\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0000¢\u0006\u0004\b9\u0010:\u001a/\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\u0004\b\u0000\u001082\u0012\u0010;\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\f\"\u00028\u0000H\u0001¢\u0006\u0004\b<\u0010=\u001a)\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d\"\u0004\b\u0000\u00108*\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\fH\u0000¢\u0006\u0004\b>\u0010=\u001a\u0013\u0010@\u001a\u00020?*\u000201H\u0000¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\u00020?*\u00020BH\u0000¢\u0006\u0004\bC\u0010D\"\u0014\u0010H\u001a\u00020E8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bF\u0010G\"\u0014\u0010K\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bI\u0010J\"\u0014\u0010M\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010L¨\u0006N"}, m29992d2 = {BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "daemon", "Ljava/util/concurrent/ThreadFactory;", "p", "(Ljava/lang/String;Z)Ljava/util/concurrent/ThreadFactory;", "Lmv/z;", "includeDefaultPort", "t", "(Lmv/z;Z)Ljava/lang/String;", "format", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "args", "j", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lew/g;", "Ljava/nio/charset/Charset;", "default", "n", "(Lew/g;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;", BuildConfig.FLAVOR, "duration", "Ljava/util/concurrent/TimeUnit;", "unit", BuildConfig.FLAVOR, "g", "(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I", BuildConfig.FLAVOR, "Luv/d;", "Lmv/y;", "s", "(Ljava/util/List;)Lmv/y;", "r", "(Lmv/y;)Ljava/util/List;", "other", "f", "(Lmv/z;Lmv/z;)Z", "Lmv/s;", "Lmv/s$d;", "c", "(Lmv/s;)Lmv/s$d;", "Lew/l0;", "timeUnit", "o", "(Lew/l0;ILjava/util/concurrent/TimeUnit;)Z", "timeout", "i", "Ljava/net/Socket;", Payload.SOURCE, "m", "(Ljava/net/Socket;Lew/g;)Z", "Lmv/h0;", "k", "(Lmv/h0;)J", "T", "v", "(Ljava/util/List;)Ljava/util/List;", "elements", "l", "([Ljava/lang/Object;)Ljava/util/List;", "w", BuildConfig.FLAVOR, "h", "(Ljava/net/Socket;)V", "Lmv/q;", "e", "(Lmv/q;)V", "Ljava/util/TimeZone;", "a", "Ljava/util/TimeZone;", "UTC", "b", "Z", "assertionsEnabled", "Ljava/lang/String;", "okHttpName", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9059q {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final TimeZone f34474a;

    /* JADX INFO: renamed from: b */
    public static final boolean f34475b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final String f34476c;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNull(timeZone);
        f34474a = timeZone;
        f34475b = false;
        String name = C8393d0.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        f34476c = StringsKt.m30457H0(StringsKt.m30456G0(name, "okhttp3."), "Client");
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final AbstractC8416s.d m37021c(@NotNull final AbstractC8416s abstractC8416s) {
        Intrinsics.checkNotNullParameter(abstractC8416s, "<this>");
        return new AbstractC8416s.d() { // from class: nv.o
            @Override // mv.AbstractC8416s.d
            /* JADX INFO: renamed from: a */
            public final AbstractC8416s mo34553a(InterfaceC8394e interfaceC8394e) {
                return C9059q.m37022d(abstractC8416s, interfaceC8394e);
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC8416s m37022d(AbstractC8416s abstractC8416s, InterfaceC8394e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractC8416s;
    }

    /* JADX INFO: renamed from: e */
    public static final void m37023e(@NotNull C8414q c8414q) {
        Intrinsics.checkNotNullParameter(c8414q, "<this>");
        if (f34475b && Thread.holdsLock(c8414q)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c8414q);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m37024f(@NotNull C8423z c8423z, @NotNull C8423z other) {
        Intrinsics.checkNotNullParameter(c8423z, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.m30301c(c8423z.getHost(), other.getHost()) && c8423z.getPort() == other.getPort() && Intrinsics.m30301c(c8423z.getScheme(), other.getScheme());
    }

    /* JADX INFO: renamed from: g */
    public static final int m37025g(@NotNull String name, long j10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 < 0) {
            throw new IllegalStateException((name + " < 0").toString());
        }
        long millis = unit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((name + " too large").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((name + " too small").toString());
    }

    /* JADX INFO: renamed from: h */
    public static final void m37026h(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!Intrinsics.m30301c(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m37027i(@NotNull InterfaceC4737l0 interfaceC4737l0, int i10, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(interfaceC4737l0, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return m37033o(interfaceC4737l0, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final String m37028j(@NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        C7258g0 c7258g0 = C7258g0.f28165a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: k */
    public static final long m37029k(@NotNull C8401h0 c8401h0) {
        Intrinsics.checkNotNullParameter(c8401h0, "<this>");
        String strM34572a = c8401h0.getHeaders().m34572a("Content-Length");
        if (strM34572a != null) {
            return C9056n.m36987C(strM34572a, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    @NotNull
    /* JADX INFO: renamed from: l */
    public static final <T> List<T> m37030l(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return m37041w(elements);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m37031m(@NotNull Socket socket, @NotNull InterfaceC4726g source) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.mo22391c2();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final Charset m37032n(@NotNull InterfaceC4726g interfaceC4726g, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(interfaceC4726g, "<this>");
        Intrinsics.checkNotNullParameter(charset, "default");
        int iMo22370J1 = interfaceC4726g.mo22370J1(C9056n.m37005m());
        if (iMo22370J1 == -1) {
            return charset;
        }
        if (iMo22370J1 == 0) {
            return Charsets.UTF_8;
        }
        if (iMo22370J1 == 1) {
            return Charsets.UTF_16BE;
        }
        if (iMo22370J1 == 2) {
            return Charsets.f28195a.m30430b();
        }
        if (iMo22370J1 == 3) {
            return Charsets.UTF_16LE;
        }
        if (iMo22370J1 == 4) {
            return Charsets.f28195a.m30429a();
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m37033o(@NotNull InterfaceC4737l0 interfaceC4737l0, int i10, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(interfaceC4737l0, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo22526c = interfaceC4737l0.mo22352t().getHasDeadline() ? interfaceC4737l0.mo22352t().mo22526c() - jNanoTime : Long.MAX_VALUE;
        interfaceC4737l0.mo22352t().mo22527d(Math.min(jMo22526c, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            C4722e c4722e = new C4722e();
            while (interfaceC4737l0.mo22351f3(c4722e, 8192L) != -1) {
                c4722e.m22384a();
            }
            if (jMo22526c == Long.MAX_VALUE) {
                interfaceC4737l0.mo22352t().mo22524a();
                return true;
            }
            interfaceC4737l0.mo22352t().mo22527d(jNanoTime + jMo22526c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo22526c == Long.MAX_VALUE) {
                interfaceC4737l0.mo22352t().mo22524a();
                return false;
            }
            interfaceC4737l0.mo22352t().mo22527d(jNanoTime + jMo22526c);
            return false;
        } catch (Throwable th2) {
            if (jMo22526c == Long.MAX_VALUE) {
                interfaceC4737l0.mo22352t().mo22524a();
            } else {
                interfaceC4737l0.mo22352t().mo22527d(jNanoTime + jMo22526c);
            }
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static final ThreadFactory m37034p(@NotNull final String name, final boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ThreadFactory() { // from class: nv.p
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C9059q.m37035q(name, z10, runnable);
            }
        };
    }

    /* JADX INFO: renamed from: q */
    public static final Thread m37035q(String str, boolean z10, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z10);
        return thread;
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public static final List<C11923d> m37036r(@NotNull C8422y c8422y) {
        Intrinsics.checkNotNullParameter(c8422y, "<this>");
        IntRange intRangeM30422q = C7285d.m30422q(0, c8422y.size());
        ArrayList arrayList = new ArrayList(C7222q.m30228u(intRangeM30422q, 10));
        Iterator<Integer> it = intRangeM30422q.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC7199e0) it).nextInt();
            arrayList.add(new C11923d(c8422y.m34574c(iNextInt), c8422y.m34577g(iNextInt)));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public static final C8422y m37037s(@NotNull List<C11923d> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        C8422y.a aVar = new C8422y.a();
        for (C11923d c11923d : list) {
            aVar.m34582d(c11923d.getName().m22456P(), c11923d.getValue().m22456P());
        }
        return aVar.m34584f();
    }

    @NotNull
    /* JADX INFO: renamed from: t */
    public static final String m37038t(@NotNull C8423z c8423z, boolean z10) {
        String host;
        Intrinsics.checkNotNullParameter(c8423z, "<this>");
        if (StringsKt.m30482a0(c8423z.getHost(), ":", false, 2, null)) {
            host = '[' + c8423z.getHost() + ']';
        } else {
            host = c8423z.getHost();
        }
        if (!z10 && c8423z.getPort() == C8423z.INSTANCE.m34644b(c8423z.getScheme())) {
            return host;
        }
        return host + ':' + c8423z.getPort();
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ String m37039u(C8423z c8423z, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m37038t(c8423z, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: v */
    public static final <T> List<T> m37040v(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return C7220p.m30215k();
        }
        if (list.size() == 1) {
            List<T> listSingletonList = Collections.singletonList(list.get(0));
            Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        Object[] array = list.toArray();
        Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
        List<T> listUnmodifiableList = Collections.unmodifiableList(C7212l.m30133e(array));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        Intrinsics.m30302d(listUnmodifiableList, "null cannot be cast to non-null type kotlin.collections.List<T of okhttp3.internal._UtilJvmKt.toImmutableList>");
        return listUnmodifiableList;
    }

    @NotNull
    /* JADX INFO: renamed from: w */
    public static final <T> List<T> m37041w(@Nullable T[] tArr) {
        if (tArr == null || tArr.length == 0) {
            return C7220p.m30215k();
        }
        if (tArr.length == 1) {
            List<T> listSingletonList = Collections.singletonList(tArr[0]);
            Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        List<T> listUnmodifiableList = Collections.unmodifiableList(C7212l.m30133e((Object[]) tArr.clone()));
        Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }
}
