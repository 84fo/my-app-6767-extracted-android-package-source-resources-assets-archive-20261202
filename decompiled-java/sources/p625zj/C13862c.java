package p625zj;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.camera.view.PreviewView;
import androidx.p637lifecycle.AbstractC0702l;
import bh.C1291n0;
import bh.C1294o0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002a1.C0054c;
import p002a1.C0055d;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C1046v1;
import p091e1.C4006c;
import p121f4.AbstractC4908k0;
import p121f4.ComponentCallbacksC4919q;
import p340ok.C9706d;
import p354p1.C9867l;
import p549x2.InterfaceC12772a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zj.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, m29992d2 = {"Lzj/c;", "Lf4/q;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "Lav/l0;", "mainDispatcher", "workerDispatcher", "Lp1/l;", "g2", "(Landroid/content/Context;Lav/l0;Lav/l0;)Lp1/l;", "Lzt/n;", BuildConfig.FLAVOR, "result", "f2", "(Ljava/lang/Object;)V", "f0", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13862c extends ComponentCallbacksC4919q {

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: zj.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m29992d2 = {"Lzj/c$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "fontPath", "Lzj/c;", "a", "(Ljava/lang/String;)Lzj/c;", "TAG", "Ljava/lang/String;", "FONT_PATH_MESSAGE", "RESULT_REQUEST_KEY", "BUNDLE_KEY_SUCCESS", "BUNDLE_KEY_URL_STRING", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13862c m52468a(@NotNull String fontPath) {
            Intrinsics.checkNotNullParameter(fontPath, "fontPath");
            C13862c c13862c = new C13862c();
            Bundle bundle = new Bundle();
            bundle.putString("FONT_PATH_MESSAGE", fontPath);
            c13862c.m23463O1(bundle);
            return c13862c;
        }

        public Companion() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d2 */
    public static final C13862c m52462d2(@NotNull String str) {
        return INSTANCE.m52468a(str);
    }

    /* JADX INFO: renamed from: e2 */
    public static final void m52463e2(C13862c c13862c, View view) {
        C13946n.Companion companion = C13946n.INSTANCE;
        c13862c.m52466f2(C13946n.m52691b(C13947o.m52700a(new Exception())));
    }

    /* JADX INFO: renamed from: h2 */
    public static /* synthetic */ C9867l m52464h2(C13862c c13862c, Context context, AbstractC1003l0 abstractC1003l0, AbstractC1003l0 abstractC1003l1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            abstractC1003l0 = C0979g1.m5663c();
        }
        if ((i10 & 4) != 0) {
            abstractC1003l1 = AbstractC1003l0.m5815T(C0979g1.m5662b(), 1, null, 2, null);
        }
        return c13862c.m52467g2(context, abstractC1003l0, abstractC1003l1);
    }

    /* JADX INFO: renamed from: i2 */
    public static final void m52465i2(BarcodeScanner barcodeScanner, C13862c c13862c, C4006c.a aVar) {
        List list = (List) aVar.m20269c(barcodeScanner);
        Barcode barcode = list != null ? (Barcode) CollectionsKt.firstOrNull(list) : null;
        Throwable thM20268b = aVar.m20268b(barcodeScanner);
        if (barcode != null) {
            Log.d("CustomCaptureFrag", "Barcode scanning succeeded.");
            C13946n.Companion companion = C13946n.INSTANCE;
            String rawValue = barcode.getRawValue();
            if (rawValue == null) {
                rawValue = BuildConfig.FLAVOR;
            }
            c13862c.m52466f2(C13946n.m52691b(rawValue));
            return;
        }
        if (thM20268b == null) {
            Log.d("CustomCaptureFrag", "No barcode detected.");
            return;
        }
        Log.w("CustomCaptureFrag", "Barcode scanning failed: " + thM20268b.getMessage(), thM20268b);
        C13946n.Companion companion2 = C13946n.INSTANCE;
        c13862c.m52466f2(C13946n.m52691b(C13947o.m52700a(thM20268b)));
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C1294o0.f5334h, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.findViewById(C1291n0.f5275f).setOnClickListener(new View.OnClickListener() { // from class: zj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C13862c.m52463e2(this.f50352a, view2);
            }
        });
        AssetManager assets = view.getContext().getApplicationContext().getAssets();
        Bundle bundleM23527t = m23527t();
        String string = bundleM23527t != null ? bundleM23527t.getString("FONT_PATH_MESSAGE") : null;
        if (string == null) {
            throw new IllegalStateException("FONT_PATH_MESSAGE not set");
        }
        if (C1336h.m7066a().mo7310i1()) {
            C9706d.m38909a("FONT_PATH_MESSAGE");
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assets, string);
        TextView textView = (TextView) view.findViewById(C1291n0.f5268b0);
        TextView textView2 = (TextView) view.findViewById(C1291n0.f5284j0);
        textView.setTypeface(typefaceCreateFromAsset);
        textView2.setTypeface(typefaceCreateFromAsset);
        PreviewView previewView = (PreviewView) view.findViewById(C1291n0.f5270c0);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C9867l c9867lM52464h2 = m52464h2(this, context, null, null, 6, null);
        c9867lM52464h2.m39445X(m23504k0());
        previewView.setController(c9867lM52464h2);
    }

    /* JADX INFO: renamed from: f2 */
    public final void m52466f2(Object result) {
        if (m23517p0()) {
            AbstractC4908k0 abstractC4908k0M23455L = m23455L();
            Bundle bundle = new Bundle();
            bundle.putBoolean("BundleKey_success", C13946n.m52697h(result));
            if (C13946n.m52696g(result)) {
                result = null;
            }
            bundle.putString("BundleKey_urlString", (String) result);
            Unit unit = Unit.f28062a;
            abstractC4908k0M23455L.m23353s1("QrCode_requestKey", bundle);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public final C9867l m52467g2(Context context, AbstractC1003l0 mainDispatcher, AbstractC1003l0 workerDispatcher) {
        C9867l c9867l = new C9867l(context);
        final BarcodeScanner client = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_QR_CODE, new int[0]).build());
        AbstractC0702l abstractC0702lMo3649a = mo3649a();
        Intrinsics.checkNotNull(client);
        abstractC0702lMo3649a.mo3678a(client);
        Intrinsics.checkNotNullExpressionValue(client, "also(...)");
        c9867l.m39396D(C1046v1.m5950a(workerDispatcher), new C4006c(C7218o.m30201d(client), 1, C1046v1.m5950a(mainDispatcher), new InterfaceC12772a() { // from class: zj.b
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C13862c.m52465i2(client, this, (C4006c.a) obj);
            }
        }));
        c9867l.m39397E(new C0054c.a().m120f(new C0055d(new Size(1280, 720), 0)).m116a());
        return c9867l;
    }
}
