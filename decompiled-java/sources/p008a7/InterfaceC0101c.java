package p008a7;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p027b7.C1123b;
import p115ew.InterfaceC4726g;
import p265l6.InterfaceC7463n;
import p584y6.Options;
import p634zt.InterfaceC13929b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.InterfaceC7259h;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0002\u0005\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH&¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\r\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, m29992d2 = {"La7/c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)V", "c", "Ly6/p;", "options", "e", "(Ly6/p;)V", BuildConfig.FLAVOR, "width", "height", "Ll6/n;", "f", "(II)Ll6/n;", "La7/c$b;", "d", "()La7/c$b;", "a", "(La7/c$b;)V", "viewBox", BuildConfig.FLAVOR, "getWidth", "()F", "getHeight", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC0101c {

    /* JADX INFO: renamed from: a7.c$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m29992d2 = {"La7/c$a;", BuildConfig.FLAVOR, "Lew/g;", Payload.SOURCE, "La7/c;", "a", "(Lew/g;)La7/c;", "xo", "b", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {

        /* JADX INFO: renamed from: xo, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.f353a;

        /* JADX INFO: renamed from: yo */
        @NotNull
        public static final a f351yo = C13974a.f352a;

        /* JADX INFO: renamed from: a7.c$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C13974a implements a, InterfaceC7259h {

            /* JADX INFO: renamed from: a */
            public static final C13974a f352a = new C13974a();

            @Override // p008a7.InterfaceC0101c.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC0101c mo294a(InterfaceC4726g interfaceC4726g) {
                return C1123b.m6326a(interfaceC4726g);
            }

            @Override // p638kotlin.jvm.internal.InterfaceC7259h
            /* JADX INFO: renamed from: b */
            public final InterfaceC13929b<?> mo295b() {
                return new C7265k(1, C1123b.class, "parseSvg", "parseSvg(Lokio/BufferedSource;)Lcoil3/svg/Svg;", 1);
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof a) && (obj instanceof InterfaceC7259h)) {
                    return Intrinsics.m30301c(mo295b(), ((InterfaceC7259h) obj).mo295b());
                }
                return false;
            }

            public final int hashCode() {
                return mo295b().hashCode();
            }
        }

        /* JADX INFO: renamed from: a7.c$a$b, reason: from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m29992d2 = {"La7/c$a$b;", BuildConfig.FLAVOR, "<init>", "()V", "La7/c$a;", "DEFAULT", "La7/c$a;", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ Companion f353a = new Companion();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC0101c mo294a(@NotNull InterfaceC4726g source);
    }

    /* JADX INFO: renamed from: a7.c$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, m29992d2 = {"La7/c$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "left", "top", "right", "bottom", "<init>", "(FFFF)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "F", "b", "()F", "d", "c", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class ViewBox {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final float left;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final float top;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final float right;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final float bottom;

        public ViewBox(float f10, float f11, float f12, float f13) {
            this.left = f10;
            this.top = f11;
            this.right = f12;
            this.bottom = f13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getRight() {
            return this.right;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getTop() {
            return this.top;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewBox)) {
                return false;
            }
            ViewBox viewBox = (ViewBox) other;
            return Float.compare(this.left, viewBox.left) == 0 && Float.compare(this.top, viewBox.top) == 0 && Float.compare(this.right, viewBox.right) == 0 && Float.compare(this.bottom, viewBox.bottom) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom);
        }

        @NotNull
        public String toString() {
            return "ViewBox(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    void mo288a(@Nullable ViewBox viewBox);

    /* JADX INFO: renamed from: b */
    void mo289b(@NotNull String value);

    /* JADX INFO: renamed from: c */
    void mo290c(@NotNull String value);

    @Nullable
    /* JADX INFO: renamed from: d */
    ViewBox mo291d();

    /* JADX INFO: renamed from: e */
    void mo292e(@NotNull Options options);

    @NotNull
    /* JADX INFO: renamed from: f */
    InterfaceC7463n mo293f(int width, int height);

    float getHeight();

    float getWidth();
}
