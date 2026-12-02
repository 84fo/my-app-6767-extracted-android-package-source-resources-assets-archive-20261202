package p277ln;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.EOFException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4722e;
import p115ew.C4728h;
import p349ou.C9807a;
import p575xu.InterfaceC12967a;
import p575xu.InterfaceC12969c;
import p575xu.InterfaceC12979m;
import p605yu.C13419m;
import p605yu.C13422p;
import p634zt.C13941i;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: ln.s */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\u0016B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006#"}, m29992d2 = {"Lln/s;", BuildConfig.FLAVOR, "Lxu/a;", Payload.TYPE, "proxiedIdentifier", "Lkotlin/Function0;", BuildConfig.FLAVOR, "description", "<init>", "(Lxu/a;Lln/s;Lkotlin/jvm/functions/Function0;)V", "Lew/h;", "e", "()Lew/h;", "toString", "()Ljava/lang/String;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "a", "Lxu/a;", "b", "Lln/s;", "c", "Lkotlin/jvm/functions/Function0;", "d", "Lzt/h;", "typeName", "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/Sequence;", "proxiedIdentifiers", "f", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7637s {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12967a type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final C7637s proxiedIdentifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Function0<String> description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h typeName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Sequence<C7637s> proxiedIdentifiers;

    /* JADX INFO: renamed from: ln.s$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lln/s$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/h;", "bytes", "Lln/s;", "a", "(Lew/h;)Lln/s;", BuildConfig.FLAVOR, "NO_PROXY_IDENTIFIER_TAG", "B", "PROXY_IDENTIFIER_TAG", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C7637s m31595a(@NotNull C4728h bytes) {
            C7637s c7637sM31595a;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            C4722e c4722e = new C4722e();
            c4722e.mo22425z1(bytes);
            try {
                String strM31564b = C7628j.m31564b(c4722e);
                byte b = c4722e.readByte();
                if (b == 0) {
                    c7637sM31595a = null;
                } else {
                    if (b != 1) {
                        throw new IllegalArgumentException("Invalid WorkflowIdentifier");
                    }
                    c7637sM31595a = C7637s.INSTANCE.m31595a(c4722e.mo22371J2());
                }
                return new C7637s(C9807a.m39208c(Class.forName(strM31564b)), c7637sM31595a, null, 4, null);
            } catch (EOFException unused) {
                throw new IllegalArgumentException("Invalid WorkflowIdentifier");
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ln.s$b */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lln/s;", "it", "a", "(Lln/s;)Lln/s;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function1<C7637s, C7637s> {

        /* JADX INFO: renamed from: i */
        public static final b f29117i = new b();

        public b() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C7637s invoke(@NotNull C7637s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.proxiedIdentifier;
        }
    }

    /* JADX INFO: renamed from: ln.s$c */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lln/s;", "it", BuildConfig.FLAVOR, "a", "(Lln/s;)Ljava/lang/CharSequence;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class c extends AbstractC7267m implements Function1<C7637s, CharSequence> {

        /* JADX INFO: renamed from: i */
        public static final c f29118i = new c();

        public c() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull C7637s it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m31593d();
        }
    }

    /* JADX INFO: renamed from: ln.s$d */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "b", "()Ljava/lang/String;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class d extends AbstractC7267m implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return C7637s.this.type instanceof InterfaceC12969c ? C9807a.m39206a((InterfaceC12969c) C7637s.this.type).getName() : C7637s.this.type.toString();
        }
    }

    public C7637s(@NotNull InterfaceC12967a type, @Nullable C7637s c7637s, @Nullable Function0<String> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.proxiedIdentifier = c7637s;
        this.description = function0;
        if (!(type instanceof InterfaceC12969c) && (!(type instanceof InterfaceC12979m) || !(((InterfaceC12979m) type).mo30378a() instanceof InterfaceC12969c))) {
            throw new IllegalArgumentException(Intrinsics.m30310l("Expected type to be either a KClass or a KType with a KClass classifier, but was ", type).toString());
        }
        this.typeName = C13941i.m52687b(EnumC13943k.PUBLICATION, new d());
        this.proxiedIdentifiers = C13419m.m51113h(this, b.f29117i);
    }

    /* JADX INFO: renamed from: d */
    public final String m31593d() {
        Object value = this.typeName.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-typeName>(...)");
        return (String) value;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final C4728h m31594e() {
        C4728h c4728h = null;
        if (!(this.type instanceof InterfaceC12969c)) {
            return null;
        }
        C7637s c7637s = this.proxiedIdentifier;
        if (c7637s != null) {
            C4728h c4728hM31594e = c7637s.m31594e();
            if (c4728hM31594e == null) {
                return null;
            }
            c4728h = c4728hM31594e;
        }
        C4722e c4722e = new C4722e();
        C7628j.m31566d(c4722e, m31593d());
        if (c4728h != null) {
            c4722e.writeByte(1);
            c4722e.mo22425z1(c4728h);
        } else {
            c4722e.writeByte(0);
        }
        return c4722e.mo22371J2();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7637s)) {
            return false;
        }
        C7637s c7637s = (C7637s) other;
        return Intrinsics.m30301c(this.type, c7637s.type) && Intrinsics.m30301c(this.proxiedIdentifier, c7637s.proxiedIdentifier);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        C7637s c7637s = this.proxiedIdentifier;
        return iHashCode + (c7637s == null ? 0 : c7637s.hashCode());
    }

    @NotNull
    public String toString() {
        Function0<String> function0 = this.description;
        String strInvoke = function0 == null ? null : function0.invoke();
        if (strInvoke != null) {
            return strInvoke;
        }
        return "WorkflowIdentifier(" + C13422p.m51129w(this.proxiedIdentifiers, null, null, null, 0, null, c.f29118i, 31, null) + ')';
    }

    public /* synthetic */ C7637s(InterfaceC12967a interfaceC12967a, C7637s c7637s, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC12967a, (i10 & 2) != 0 ? null : c7637s, (i10 & 4) != 0 ? null : function0);
    }
}
