package p536wl;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.designfoundationsplatforminterface.generated.ColorTokenVariants;
import com.roblox.protocols.designfoundationsplatforminterface.generated.DesignTokens;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wl.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0003J/\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lwl/d;", "Lwl/c;", "<init>", "()V", BuildConfig.FLAVOR, "key", "Lwl/a;", "b", "(Ljava/lang/String;)Lwl/a;", "Lcom/roblox/protocols/designfoundationsplatforminterface/generated/DesignTokens;", "colorTokens", BuildConfig.FLAVOR, "e", "(Lcom/roblox/protocols/designfoundationsplatforminterface/generated/DesignTokens;)V", "d", BuildConfig.FLAVOR, "Lcom/roblox/protocols/designfoundationsplatforminterface/generated/ColorTokenVariants;", "f", "(Ljava/util/Map;)Ljava/util/Map;", "Ldv/c0;", "a", "Ldv/c0;", "_tokenMap", "Ldv/h;", "Ldv/h;", "()Ldv/h;", "tokenUpdates", BuildConfig.FLAVOR, "c", "()Z", "hasTokens", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12619d implements InterfaceC12618c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<Map<String, AndroidColorToken>> _tokenMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<Unit> tokenUpdates;

    /* JADX INFO: renamed from: wl.d$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC3920h<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f46105a;

        /* JADX INFO: renamed from: wl.d$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14272a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f46106a;

            /* JADX INFO: renamed from: wl.d$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.roblox.protocols.designfoundations.DesignFoundationsPlatformHandler$special$$inlined$map$1$2", m26366f = "DesignFoundationsPlatformHandler.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit", m26369v = 1)
            public static final class C14273a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public int f46107A;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f46108t;

                /* JADX INFO: renamed from: u */
                public int f46109u;

                /* JADX INFO: renamed from: v */
                public Object f46110v;

                /* JADX INFO: renamed from: x */
                public Object f46112x;

                /* JADX INFO: renamed from: y */
                public Object f46113y;

                /* JADX INFO: renamed from: z */
                public Object f46114z;

                public C14273a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f46108t = obj;
                    this.f46109u |= Integer.MIN_VALUE;
                    return C14272a.this.emit(null, this);
                }
            }

            public C14272a(InterfaceC3922i interfaceC3922i) {
                this.f46106a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                C14273a c14273a;
                if (interfaceC4681b instanceof C14273a) {
                    c14273a = (C14273a) interfaceC4681b;
                    int i10 = c14273a.f46109u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14273a.f46109u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14273a = new C14273a(interfaceC4681b);
                    }
                } else {
                    c14273a = new C14273a(interfaceC4681b);
                }
                Object obj2 = c14273a.f46108t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14273a.f46109u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f46106a;
                    Unit unit = Unit.f28062a;
                    c14273a.f46110v = C6015l.m26378a(obj);
                    c14273a.f46112x = C6015l.m26378a(c14273a);
                    c14273a.f46113y = C6015l.m26378a(obj);
                    c14273a.f46114z = C6015l.m26378a(interfaceC3922i);
                    c14273a.f46107A = 0;
                    c14273a.f46109u = 1;
                    if (interfaceC3922i.emit(unit, c14273a) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj2);
                }
                return Unit.f28062a;
            }
        }

        public a(InterfaceC3920h interfaceC3920h) {
            this.f46105a = interfaceC3920h;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super Unit> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f46105a.collect(new C14272a(interfaceC3922i), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    public C12619d() {
        InterfaceC3911c0<Map<String, AndroidColorToken>> interfaceC3911c0M20075a = C3941r0.m20075a(C7211k0.m30117j());
        this._tokenMap = interfaceC3911c0M20075a;
        this.tokenUpdates = new a(interfaceC3911c0M20075a);
    }

    @Override // p536wl.InterfaceC12618c
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC3920h<Unit> mo48253a() {
        return this.tokenUpdates;
    }

    @Override // p536wl.InterfaceC12618c
    @Nullable
    /* JADX INFO: renamed from: b */
    public AndroidColorToken mo48254b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._tokenMap.getValue().get(key);
    }

    @Override // p536wl.InterfaceC12618c
    /* JADX INFO: renamed from: c */
    public boolean mo48255c() {
        return !this._tokenMap.getValue().isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final void m48256d() {
        this._tokenMap.setValue(C7211k0.m30117j());
    }

    /* JADX INFO: renamed from: e */
    public final void m48257e(@NotNull DesignTokens colorTokens) {
        Intrinsics.checkNotNullParameter(colorTokens, "colorTokens");
        InterfaceC3911c0<Map<String, AndroidColorToken>> interfaceC3911c0 = this._tokenMap;
        HashMap<String, ColorTokenVariants> colorTokens2 = colorTokens.getColorTokens();
        Intrinsics.checkNotNullExpressionValue(colorTokens2, "getColorTokens(...)");
        interfaceC3911c0.setValue(m48258f(colorTokens2));
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, AndroidColorToken> m48258f(Map<String, ColorTokenVariants> colorTokens) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7209j0.m30112f(colorTokens.size()));
        Iterator<T> it = colorTokens.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C12620e.m48260b((ColorTokenVariants) entry.getValue()));
        }
        return linkedHashMap;
    }
}
