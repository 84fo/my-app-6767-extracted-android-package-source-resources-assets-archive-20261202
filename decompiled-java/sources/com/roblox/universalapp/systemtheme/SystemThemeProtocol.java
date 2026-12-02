package com.roblox.universalapp.systemtheme;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.webkit.ValueCallback;
import androidx.annotation.Keep;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import cl.C1667b;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.roblox.universalapp.messagebus.Callback;
import com.roblox.universalapp.messagebus.Connection;
import com.roblox.universalapp.messagebus.MessageBus;
import com.roblox.universalapp.systemtheme.SystemThemeProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p019av.C0979g1;
import p019av.C0985h2;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0948a0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p079dl.C3873j;
import p140fu.C5447c;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00048;3uB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010'2\u0006\u0010+\u001a\u00020'H\u0003¢\u0006\u0004\b,\u0010-J'\u00100\u001a\u00020'2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'2\u0006\u0010+\u001a\u00020'H\u0003¢\u0006\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u0010:\u001a\n 7*\u0004\u0018\u000106068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R#\u0010?\u001a\n 7*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R#\u0010B\u001a\n 7*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>R#\u0010E\u001a\n 7*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010<\u001a\u0004\bD\u0010>R#\u0010H\u001a\n 7*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010<\u001a\u0004\bG\u0010>R#\u0010K\u001a\n 7*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010<\u001a\u0004\bJ\u0010>R\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010Y\u001a\n\u0012\u0004\u0012\u00020U\u0018\u00010T8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bV\u0010W\u0012\u0004\bX\u0010\u0003R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010\\R\u0018\u0010e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010\\R\u0018\u0010j\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010q\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006v"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol;", "Landroidx/lifecycle/f;", "<init>", "()V", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onCreate", "(Landroidx/lifecycle/s;)V", "onResume", "C", "onDestroy", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$d;", "listener", "O", "(Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$d;)V", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$b;", "K", "(Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$b;)V", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$a;", "H", "(Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$a;)V", "Lorg/json/JSONObject;", "jsonObject", "E", "(Lorg/json/JSONObject;)V", "D", BuildConfig.FLAVOR, "isSystemThemeAvailable", "()Z", BuildConfig.FLAVOR, "getSystemTheme", "()I", "F", "G", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;", "themeValue", "Q", "(Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;)V", BuildConfig.FLAVOR, "shouldHide", "L", "(Ljava/lang/String;)V", "path", "w", "(Ljava/lang/String;)Ljava/lang/String;", "cookieName", "cookieValue", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lav/p0;", "b", "Lav/p0;", "handlerScope", "Lcom/roblox/universalapp/messagebus/MessageBus;", "kotlin.jvm.PlatformType", "c", "Lcom/roblox/universalapp/messagebus/MessageBus;", "messageBus", "d", "Lzt/h;", "B", "()Ljava/lang/String;", "themeUpdatedMessageId", "e", "z", "setThemeMessageId", "f", "A", "themeParamKey", "g", "y", "setClassicThemeActiveMessageId", "h", "x", "setAppIconMessageId", "Landroid/os/HandlerThread;", "i", "Landroid/os/HandlerThread;", "cookieHandlerThread", "Landroid/os/Handler;", "j", "Landroid/os/Handler;", "cookieHandler", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "k", "Ljava/lang/ref/WeakReference;", "getContextRef$annotations", "contextRef", "Lcom/roblox/universalapp/messagebus/Connection;", "l", "Lcom/roblox/universalapp/messagebus/Connection;", "setThemeConn", "m", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$d;", "themeListener", "n", "setClassicThemeConn", "o", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$b;", "classicThemeListener", "p", "setAppIconConn", "q", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$a;", "appIconListener", "Lav/d2;", "r", "Lav/d2;", "handlerJob", "s", "Ljava/lang/Integer;", "lastPublishedSystemTheme", "t", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;", "lastSetTheme", "a", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class SystemThemeProtocol implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final SystemThemeProtocol f12888a = new SystemThemeProtocol();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 handlerScope = C1025q0.m5911a(C0979g1.m5661a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final MessageBus messageBus = MessageBus.getInstance();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h themeUpdatedMessageId = C13941i.m52686a(new Function0() { // from class: en.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemThemeProtocol.m16545U();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setThemeMessageId = C13941i.m52686a(new Function0() { // from class: en.b
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemThemeProtocol.m16541P();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h themeParamKey = C13941i.m52686a(new Function0() { // from class: en.c
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemThemeProtocol.m16544T();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setClassicThemeActiveMessageId = C13941i.m52686a(new Function0() { // from class: en.d
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemThemeProtocol.m16538J();
        }
    });

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h setAppIconMessageId = C13941i.m52686a(new Function0() { // from class: en.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SystemThemeProtocol.m16537I();
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final HandlerThread cookieHandlerThread;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Handler cookieHandler;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public static WeakReference<Context> contextRef;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static Connection setThemeConn;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public static InterfaceC3190d themeListener;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public static Connection setClassicThemeConn;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @Nullable
    public static InterfaceC3188b classicThemeListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public static Connection setAppIconConn;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    public static InterfaceC3187a appIconListener;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    public static InterfaceC0965d2 handlerJob;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    public static Integer lastPublishedSystemTheme;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public static EnumC3189c lastSetTheme;

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface InterfaceC3187a {
        /* JADX INFO: renamed from: a */
        void mo6863a(@NotNull String name);
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "active", BuildConfig.FLAVOR, "a", "(Z)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface InterfaceC3188b {
        /* JADX INFO: renamed from: a */
        void mo6829a(boolean active);
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$c */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011j\u0002\b\tj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "themeName", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", BuildConfig.FLAVOR, "d", "()Z", "a", "I", "c", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "e", "f", "g", "h", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum EnumC3189c {
        ERROR(0, BuildConfig.FLAVOR),
        LIGHT(1, "light"),
        DARK(2, "dark"),
        SYSTEM_LIGHT(3, "light"),
        SYSTEM_DARK(4, "dark");


        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int value;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String themeName;

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ InterfaceC6361a f12915j = C6362b.m27375a(m16583a());

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$c$a, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "value", "Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;", "a", "(I)Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$c;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0017  */
            /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
            @NotNull
            /* JADX INFO: renamed from: a */
            public final EnumC3189c m16587a(int value) {
                for (EnumC3189c enumC3189c : EnumC3189c.values()) {
                    if (enumC3189c.getValue() == value) {
                        if (enumC3189c == null) {
                            return EnumC3189c.ERROR;
                        }
                        return enumC3189c;
                    }
                }
                enumC3189c = null;
                if (enumC3189c == null) {
                    return EnumC3189c.ERROR;
                }
                return enumC3189c;
            }

            public Companion() {
            }
        }

        EnumC3189c(int i10, String str) {
            this.value = i10;
            this.themeName = str;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getThemeName() {
            return this.themeName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m16586d() {
            return this == SYSTEM_LIGHT || this == SYSTEM_DARK;
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$d */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lcom/roblox/universalapp/systemtheme/SystemThemeProtocol$d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "themeName", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface InterfaceC3190d {
        /* JADX INFO: renamed from: a */
        void mo6862a(@NotNull String themeName);
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.systemtheme.SystemThemeProtocol$onCreate$2", m26366f = "SystemThemeProtocol.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3191e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12918t;

        public C3191e(InterfaceC4681b<? super C3191e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3191e(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3191e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12918t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            MessageBus messageBus = SystemThemeProtocol.messageBus;
            final SystemThemeProtocol systemThemeProtocol = SystemThemeProtocol.f12888a;
            SystemThemeProtocol.setThemeConn = messageBus.subscribe(systemThemeProtocol.m16582z(), new Callback() { // from class: en.j
                @Override // com.roblox.universalapp.messagebus.Callback
                public final void run(JSONObject jSONObject) {
                    systemThemeProtocol.m16573F(jSONObject);
                }
            });
            SystemThemeProtocol.setClassicThemeConn = SystemThemeProtocol.messageBus.subscribe(systemThemeProtocol.m16581y(), new Callback() { // from class: en.k
                @Override // com.roblox.universalapp.messagebus.Callback
                public final void run(JSONObject jSONObject) {
                    systemThemeProtocol.m16572E(jSONObject);
                }
            });
            SystemThemeProtocol.setAppIconConn = SystemThemeProtocol.messageBus.subscribe(systemThemeProtocol.m16580x(), new Callback() { // from class: en.l
                @Override // com.roblox.universalapp.messagebus.Callback
                public final void run(JSONObject jSONObject) {
                    systemThemeProtocol.m16571D(jSONObject);
                }
            });
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.systemtheme.SystemThemeProtocol$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.systemtheme.SystemThemeProtocol$publishSystemThemeUpdatedMessage$1$1", m26366f = "SystemThemeProtocol.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3192f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12919t;

        public C3192f(InterfaceC4681b<? super C3192f> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3192f(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3192f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f12919t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            SystemThemeProtocol.messageBus.publish(SystemThemeProtocol.f12888a.m16569B(), new JSONObject());
            return Unit.f28062a;
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("CookieThread");
        handlerThread.start();
        cookieHandlerThread = handlerThread;
        cookieHandler = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: I */
    public static final String m16537I() {
        return MessageBus.getMessageId(JNISystemThemeProtocol.getProtocolName(), "systemThemeSetAppIcon");
    }

    /* JADX INFO: renamed from: J */
    public static final String m16538J() {
        return MessageBus.getMessageId(JNISystemThemeProtocol.getProtocolName(), "systemThemeSetClassicThemeActive");
    }

    /* JADX INFO: renamed from: M */
    public static final void m16539M(String str, String str2) {
        C3873j.m19806e().mo19813i(str, str2, new ValueCallback() { // from class: en.h
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                SystemThemeProtocol.m16540N((Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: N */
    public static final void m16540N(Boolean bool) {
    }

    /* JADX INFO: renamed from: P */
    public static final String m16541P() {
        return MessageBus.getMessageId(JNISystemThemeProtocol.getProtocolName(), JNISystemThemeProtocol.getSystemThemeSetThemeMessage());
    }

    /* JADX INFO: renamed from: R */
    public static final void m16542R(String str, String str2) {
        C3873j.m19806e().mo19813i(str, str2, new ValueCallback() { // from class: en.i
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                SystemThemeProtocol.m16543S((Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public static final void m16543S(Boolean bool) {
    }

    /* JADX INFO: renamed from: T */
    public static final String m16544T() {
        return JNISystemThemeProtocol.getSystemThemeParamKey();
    }

    /* JADX INFO: renamed from: U */
    public static final String m16545U() {
        return MessageBus.getMessageId(JNISystemThemeProtocol.getProtocolName(), JNISystemThemeProtocol.getSystemThemeUpdatedMessage());
    }

    @Keep
    public static final int getSystemTheme() {
        Context context;
        WeakReference<Context> weakReference = contextRef;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return EnumC3189c.ERROR.getValue();
        }
        int i10 = context.getResources().getConfiguration().uiMode & 48;
        if (i10 != 16) {
            return i10 != 32 ? EnumC3189c.ERROR.getValue() : EnumC3189c.SYSTEM_DARK.getValue();
        }
        return EnumC3189c.SYSTEM_LIGHT.getValue();
    }

    @Keep
    public static final boolean isSystemThemeAvailable() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: renamed from: v */
    public static final String m16566v(String cookieName, String cookieValue, String path) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cookieName + "=" + cookieValue);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("; Path=");
        sb3.append(path);
        sb2.append(sb3.toString());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: w */
    public static final String m16567w(String path) {
        String str;
        C1667b c1667bM9084c = C1672g.m9084c();
        if (c1667bM9084c == null || (str = c1667bM9084c.f7208a) == null) {
            return null;
        }
        return "www." + str + path;
    }

    /* JADX INFO: renamed from: A */
    public final String m16568A() {
        return (String) themeParamKey.getValue();
    }

    /* JADX INFO: renamed from: B */
    public final String m16569B() {
        return (String) themeUpdatedMessageId.getValue();
    }

    /* JADX INFO: renamed from: C */
    public final void m16570C() {
        m16574G();
    }

    /* JADX INFO: renamed from: D */
    public final void m16571D(JSONObject jsonObject) {
        InterfaceC3187a interfaceC3187a;
        Object objOpt = jsonObject.opt("AppIconName");
        String str = objOpt instanceof String ? (String) objOpt : null;
        if (str == null || (interfaceC3187a = appIconListener) == null) {
            return;
        }
        interfaceC3187a.mo6863a(str);
    }

    /* JADX INFO: renamed from: E */
    public final void m16572E(JSONObject jsonObject) {
        boolean zOptBoolean = jsonObject.optBoolean("ClassicThemeActive", false);
        InterfaceC3188b interfaceC3188b = classicThemeListener;
        if (interfaceC3188b != null) {
            interfaceC3188b.mo6829a(zOptBoolean);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m16573F(JSONObject jsonObject) {
        String strOptString = jsonObject.optString(m16568A());
        Intrinsics.checkNotNull(strOptString);
        Integer intOrNull = StringsKt.toIntOrNull(strOptString);
        if (intOrNull != null) {
            EnumC3189c enumC3189cM16587a = EnumC3189c.INSTANCE.m16587a(intOrNull.intValue());
            if (enumC3189cM16587a != null) {
                lastSetTheme = enumC3189cM16587a;
                SystemThemeProtocol systemThemeProtocol = f12888a;
                systemThemeProtocol.m16579Q(enumC3189cM16587a);
                systemThemeProtocol.m16577L("True");
                InterfaceC3190d interfaceC3190d = themeListener;
                if (interfaceC3190d != null) {
                    interfaceC3190d.mo6862a(enumC3189cM16587a.getThemeName());
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m16574G() {
        EnumC3189c enumC3189c = lastSetTheme;
        if (enumC3189c == null || enumC3189c.m16586d()) {
            int systemTheme = getSystemTheme();
            Integer num = lastPublishedSystemTheme;
            if (num != null && num.intValue() == systemTheme) {
                return;
            }
            lastPublishedSystemTheme = Integer.valueOf(systemTheme);
            InterfaceC0965d2 interfaceC0965d2 = handlerJob;
            if (interfaceC0965d2 != null) {
                C0997k.m5804d(handlerScope, interfaceC0965d2, null, new C3192f(null), 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m16575H(@NotNull InterfaceC3187a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        appIconListener = listener;
    }

    /* JADX INFO: renamed from: K */
    public final void m16576K(@NotNull InterfaceC3188b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        classicThemeListener = listener;
    }

    /* JADX INFO: renamed from: L */
    public final void m16577L(String shouldHide) {
        final String strM16567w = m16567w("/my/account");
        if (strM16567w == null) {
            return;
        }
        final String strM16566v = m16566v("RBXHideThemeSetting", shouldHide, "/my/account");
        cookieHandler.post(new Runnable() { // from class: en.g
            @Override // java.lang.Runnable
            public final void run() {
                SystemThemeProtocol.m16539M(strM16567w, strM16566v);
            }
        });
    }

    /* JADX INFO: renamed from: O */
    public final void m16578O(@NotNull InterfaceC3190d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        themeListener = listener;
    }

    /* JADX INFO: renamed from: Q */
    public final void m16579Q(EnumC3189c themeValue) {
        final String strM16567w = m16567w("/");
        if (strM16567w == null) {
            return;
        }
        final String strM16566v = m16566v("RBXThemeOverride", themeValue.getThemeName(), "/");
        cookieHandler.post(new Runnable() { // from class: en.f
            @Override // java.lang.Runnable
            public final void run() {
                SystemThemeProtocol.m16542R(strM16567w, strM16566v);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Context context = owner instanceof Context ? (Context) owner : null;
        contextRef = context != null ? new WeakReference<>(context) : null;
        InterfaceC0948a0 interfaceC0948a0M5687b = C0985h2.m5687b(null, 1, null);
        handlerJob = interfaceC0948a0M5687b;
        C0997k.m5804d(handlerScope, interfaceC0948a0M5687b, null, new C3191e(null), 2, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        contextRef = null;
        themeListener = null;
        classicThemeListener = null;
        appIconListener = null;
        Connection connection = setThemeConn;
        if (connection != null) {
            connection.disconnect();
        }
        Connection connection2 = setClassicThemeConn;
        if (connection2 != null) {
            connection2.disconnect();
        }
        Connection connection3 = setAppIconConn;
        if (connection3 != null) {
            connection3.disconnect();
        }
        InterfaceC0965d2 interfaceC0965d2 = handlerJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        handlerJob = null;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onResume(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        m16574G();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }

    /* JADX INFO: renamed from: x */
    public final String m16580x() {
        return (String) setAppIconMessageId.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final String m16581y() {
        return (String) setClassicThemeActiveMessageId.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final String m16582z() {
        return (String) setThemeMessageId.getValue();
    }
}
