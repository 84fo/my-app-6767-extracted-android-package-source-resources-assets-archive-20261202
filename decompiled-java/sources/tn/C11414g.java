package tn;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.Intrinsics;
import sn.InterfaceC11063w0;

/* JADX INFO: renamed from: tn.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Ltn/g;", "Ltn/e;", "Ltn/j;", "idFrontAnalyzer", "Ltn/d;", "barcodePdf417Analyzer", "<init>", "(Ltn/j;Ltn/d;)V", "Lsn/l0;", "image", "Landroid/graphics/Rect;", "viewfinderRect", "Lzt/n;", "Ltn/a;", "a", "(Lsn/l0;Landroid/graphics/Rect;Leu/b;)Ljava/lang/Object;", "Ltn/j;", "b", "Ltn/d;", BuildConfig.FLAVOR, "Lsn/w0$c;", "c", "Ljava/util/Map;", "analyzers", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11414g implements InterfaceC11412e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11417j idFrontAnalyzer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11411d barcodePdf417Analyzer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<InterfaceC11412e, InterfaceC11063w0.c> analyzers;

    /* JADX INFO: renamed from: tn.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.analyzers.FrontOrBackAnalyzer", m26366f = "FrontOrBackAnalyzer.kt", m26367l = {27}, m26368m = "analyze-0E7RQCE")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f41999B;

        /* JADX INFO: renamed from: t */
        public Object f42000t;

        /* JADX INFO: renamed from: u */
        public Object f42001u;

        /* JADX INFO: renamed from: v */
        public Object f42002v;

        /* JADX INFO: renamed from: w */
        public Object f42003w;

        /* JADX INFO: renamed from: x */
        public Object f42004x;

        /* JADX INFO: renamed from: y */
        public Object f42005y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f42006z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42006z = obj;
            this.f41999B |= Integer.MIN_VALUE;
            Object objMo44580a = C11414g.this.mo44580a(null, null, this);
            return objMo44580a == C5447c.m24843e() ? objMo44580a : C13946n.m52690a(objMo44580a);
        }
    }

    public C11414g(@NotNull C11417j idFrontAnalyzer, @NotNull C11411d barcodePdf417Analyzer) {
        Intrinsics.checkNotNullParameter(idFrontAnalyzer, "idFrontAnalyzer");
        Intrinsics.checkNotNullParameter(barcodePdf417Analyzer, "barcodePdf417Analyzer");
        this.idFrontAnalyzer = idFrontAnalyzer;
        this.barcodePdf417Analyzer = barcodePdf417Analyzer;
        this.analyzers = C7211k0.m30120m(C13951s.m52708a(barcodePdf417Analyzer, InterfaceC11063w0.c.Back), C13951s.m52708a(idFrontAnalyzer, InterfaceC11063w0.c.Front));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0096 -> B:21:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // tn.InterfaceC11412e
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: a */
    public java.lang.Object mo44580a(@org.jetbrains.annotations.NotNull sn.InterfaceC11041l0 r10, @org.jetbrains.annotations.Nullable android.graphics.Rect r11, @org.jetbrains.annotations.NotNull eu.InterfaceC4681b<? super p634zt.C13946n<? extends tn.AbstractC11408a>> r12) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tn.C11414g.mo44580a(sn.l0, android.graphics.Rect, eu.b):java.lang.Object");
    }
}
