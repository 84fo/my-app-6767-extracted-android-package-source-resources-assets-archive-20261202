package p581y3;

import androidx.datastore.preferences.protobuf.AbstractC0610g;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p468u3.C11600d;
import p468u3.InterfaceC11595a0;
import p550x3.C12784d;
import p550x3.C12786f;
import p550x3.C12787g;
import p550x3.C12788h;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y3.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Ly3/h;", "Lu3/a0;", "Ly3/f;", "<init>", "()V", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Leu/b;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", BuildConfig.FLAVOR, "d", "(Ly3/f;Ljava/io/OutputStream;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "value", "Lx3/h;", "c", "(Ljava/lang/Object;)Lx3/h;", BuildConfig.FLAVOR, "name", "Ly3/c;", "mutablePreferences", "a", "(Ljava/lang/String;Lx3/h;Ly3/c;)V", "b", "()Ly3/f;", "defaultValue", "datastore-preferences-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C13049h implements InterfaceC11595a0<AbstractC13047f> {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13049h f47798a = new C13049h();

    /* JADX INFO: renamed from: y3.h$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47799a;

        static {
            int[] iArr = new int[C12788h.b.values().length];
            try {
                iArr[C12788h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C12788h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C12788h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C12788h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C12788h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C12788h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C12788h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C12788h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C12788h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f47799a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m49853a(String name, C12788h value, C13044c mutablePreferences) throws C11600d {
        C12788h.b bVarM48640m0 = value.m48640m0();
        switch (bVarM48640m0 == null ? -1 : a.f47799a[bVarM48640m0.ordinal()]) {
            case -1:
                throw new C11600d("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new C13944l();
            case 1:
                mutablePreferences.m49839i(C13050i.m49857a(name), Boolean.valueOf(value.m48632d0()));
                return;
            case 2:
                mutablePreferences.m49839i(C13050i.m49860d(name), Float.valueOf(value.m48635h0()));
                return;
            case 3:
                mutablePreferences.m49839i(C13050i.m49859c(name), Double.valueOf(value.m48634g0()));
                return;
            case 4:
                mutablePreferences.m49839i(C13050i.m49861e(name), Integer.valueOf(value.m48636i0()));
                return;
            case 5:
                mutablePreferences.m49839i(C13050i.m49862f(name), Long.valueOf(value.m48637j0()));
                return;
            case 6:
                AbstractC13047f.a<String> aVarM49863g = C13050i.m49863g(name);
                String strM48638k0 = value.m48638k0();
                Intrinsics.checkNotNullExpressionValue(strM48638k0, "value.string");
                mutablePreferences.m49839i(aVarM49863g, strM48638k0);
                return;
            case 7:
                AbstractC13047f.a<Set<String>> aVarM49864h = C13050i.m49864h(name);
                List<String> listM48619Z = value.m48639l0().m48619Z();
                Intrinsics.checkNotNullExpressionValue(listM48619Z, "value.stringSet.stringsList");
                mutablePreferences.m49839i(aVarM49864h, CollectionsKt.m30018Q0(listM48619Z));
                return;
            case 8:
                AbstractC13047f.a<byte[]> aVarM49858b = C13050i.m49858b(name);
                byte[] bArrM2696v = value.m48633e0().m2696v();
                Intrinsics.checkNotNullExpressionValue(bArrM2696v, "value.bytes.toByteArray()");
                mutablePreferences.m49839i(aVarM49858b, bArrM2696v);
                return;
            case 9:
                throw new C11600d("Value not set.", null, 2, null);
        }
    }

    @Override // p468u3.InterfaceC11595a0
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC13047f getDefaultValue() {
        return C13048g.m49851a();
    }

    /* JADX INFO: renamed from: c */
    public final C12788h m49855c(Object value) {
        if (value instanceof Boolean) {
            C12788h c12788hBuild = C12788h.m48631n0().m48649G(((Boolean) value).booleanValue()).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild, "newBuilder().setBoolean(value).build()");
            return c12788hBuild;
        }
        if (value instanceof Float) {
            C12788h c12788hBuild2 = C12788h.m48631n0().m48652M(((Number) value).floatValue()).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild2, "newBuilder().setFloat(value).build()");
            return c12788hBuild2;
        }
        if (value instanceof Double) {
            C12788h c12788hBuild3 = C12788h.m48631n0().m48651J(((Number) value).doubleValue()).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild3, "newBuilder().setDouble(value).build()");
            return c12788hBuild3;
        }
        if (value instanceof Integer) {
            C12788h c12788hBuild4 = C12788h.m48631n0().m48653O(((Number) value).intValue()).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild4, "newBuilder().setInteger(value).build()");
            return c12788hBuild4;
        }
        if (value instanceof Long) {
            C12788h c12788hBuild5 = C12788h.m48631n0().m48654P(((Number) value).longValue()).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild5, "newBuilder().setLong(value).build()");
            return c12788hBuild5;
        }
        if (value instanceof String) {
            C12788h c12788hBuild6 = C12788h.m48631n0().m48655R((String) value).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild6, "newBuilder().setString(value).build()");
            return c12788hBuild6;
        }
        if (value instanceof Set) {
            C12788h.a aVarM48631n0 = C12788h.m48631n0();
            C12787g.a aVarM48616a0 = C12787g.m48616a0();
            Intrinsics.m30302d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            C12788h c12788hBuild7 = aVarM48631n0.m48656S(aVarM48616a0.m48620G((Set) value)).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild7, "newBuilder()\n           …                 .build()");
            return c12788hBuild7;
        }
        if (value instanceof byte[]) {
            C12788h c12788hBuild8 = C12788h.m48631n0().m48650H(AbstractC0610g.m2682e((byte[]) value)).build();
            Intrinsics.checkNotNullExpressionValue(c12788hBuild8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return c12788hBuild8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + value.getClass().getName());
    }

    @Override // p468u3.InterfaceC11595a0
    @Nullable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object writeTo(@NotNull AbstractC13047f abstractC13047f, @NotNull OutputStream outputStream, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Map<AbstractC13047f.a<?>, Object> mapMo49833a = abstractC13047f.mo49833a();
        C12786f.a aVarM48606a0 = C12786f.m48606a0();
        for (Map.Entry<AbstractC13047f.a<?>, Object> entry : mapMo49833a.entrySet()) {
            aVarM48606a0.m48612G(entry.getKey().getName(), m49855c(entry.getValue()));
        }
        aVarM48606a0.build().m2571p(outputStream);
        return Unit.f28062a;
    }

    @Override // p468u3.InterfaceC11595a0
    @Nullable
    public Object readFrom(@NotNull InputStream inputStream, @NotNull InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) throws C11600d {
        C12786f c12786fM48603a = C12784d.INSTANCE.m48603a(inputStream);
        C13044c c13044cM49852b = C13048g.m49852b(new AbstractC13047f.b[0]);
        Map<String, C12788h> mapM48609X = c12786fM48603a.m48609X();
        Intrinsics.checkNotNullExpressionValue(mapM48609X, "preferencesProto.preferencesMap");
        for (Map.Entry<String, C12788h> entry : mapM48609X.entrySet()) {
            String name = entry.getKey();
            C12788h value = entry.getValue();
            C13049h c13049h = f47798a;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            c13049h.m49853a(name, value, c13044cM49852b);
        }
        return c13044cM49852b.m49847d();
    }
}
