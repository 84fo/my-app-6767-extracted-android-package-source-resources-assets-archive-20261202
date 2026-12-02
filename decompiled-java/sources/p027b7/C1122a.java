package p027b7;

import android.graphics.RectF;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008a7.C0100b;
import p008a7.C0106h;
import p008a7.C0107i;
import p008a7.InterfaceC0101c;
import p265l6.InterfaceC7463n;
import p553x7.C12802f;
import p553x7.C12803g;
import p584y6.Options;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: b7.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R(\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0016\u0010\u001eR\u0014\u0010\u0011\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010\u0012\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"¨\u0006$"}, m29992d2 = {"Lb7/a;", "La7/c;", "Lx7/g;", "svg", "<init>", "(Lx7/g;)V", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)V", "c", "Ly6/p;", "options", "e", "(Ly6/p;)V", BuildConfig.FLAVOR, "width", "height", "Ll6/n;", "f", "(II)Ll6/n;", "a", "Lx7/g;", "Lx7/f;", "Lx7/f;", "renderOptions", "La7/c$b;", "d", "()La7/c$b;", "(La7/c$b;)V", "viewBox", BuildConfig.FLAVOR, "getWidth", "()F", "getHeight", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1122a implements InterfaceC0101c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C12803g svg;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C12802f renderOptions;

    public C1122a(@NotNull C12803g c12803g) {
        this.svg = c12803g;
    }

    @Override // p008a7.InterfaceC0101c
    /* JADX INFO: renamed from: a */
    public void mo288a(@Nullable InterfaceC0101c.ViewBox viewBox) {
        if (viewBox == null) {
            throw new UnsupportedOperationException();
        }
        this.svg.m48768s(viewBox.getLeft(), viewBox.getTop(), C0107i.m313b(viewBox), C0107i.m312a(viewBox));
    }

    @Override // p008a7.InterfaceC0101c
    /* JADX INFO: renamed from: b */
    public void mo289b(@NotNull String value) {
        this.svg.m48769t(value);
    }

    @Override // p008a7.InterfaceC0101c
    /* JADX INFO: renamed from: c */
    public void mo290c(@NotNull String value) {
        this.svg.m48767r(value);
    }

    @Override // p008a7.InterfaceC0101c
    @Nullable
    /* JADX INFO: renamed from: d */
    public InterfaceC0101c.ViewBox mo291d() {
        RectF rectFM48758g = this.svg.m48758g();
        if (rectFM48758g != null) {
            return new InterfaceC0101c.ViewBox(rectFM48758g.left, rectFM48758g.top, rectFM48758g.right, rectFM48758g.bottom);
        }
        return null;
    }

    @Override // p008a7.InterfaceC0101c
    /* JADX INFO: renamed from: e */
    public void mo292e(@NotNull Options options) {
        String strM287a = C0100b.m287a(options);
        if (strM287a != null) {
            C12802f c12802f = new C12802f();
            c12802f.m48742a(strM287a);
            this.renderOptions = c12802f;
        }
    }

    @Override // p008a7.InterfaceC0101c
    @NotNull
    /* JADX INFO: renamed from: f */
    public InterfaceC7463n mo293f(int width, int height) {
        return new C0106h(this.svg, this.renderOptions, width, height);
    }

    @Override // p008a7.InterfaceC0101c
    public float getHeight() {
        return this.svg.m48757f();
    }

    @Override // p008a7.InterfaceC0101c
    public float getWidth() {
        return this.svg.m48759h();
    }
}
