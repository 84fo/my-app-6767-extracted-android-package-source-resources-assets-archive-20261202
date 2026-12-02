package no;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import aq.C0920v;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import ls.InterfaceC7689j;
import lu.C7712b;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p143g.C5483j;
import p143g.C5484k;
import p158h.C6067f;
import p277ln.InterfaceC7633o;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: no.y2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0003\u0013\u0011\u001eB/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001c\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m29992d2 = {"Lno/y2;", "Lln/o;", "Lno/y2$c;", "Lls/j;", BuildConfig.FLAVOR, "key", "Landroid/content/Context;", "context", "Ler/c;", "sdkFilesManager", "Lkotlin/Function0;", BuildConfig.FLAVOR, "launchPicker", "<init>", "(Ljava/lang/String;Landroid/content/Context;Ler/c;Lkotlin/jvm/functions/Function0;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", "Ldv/i;", BuildConfig.FLAVOR, "Landroid/net/Uri;", "documentSelectResult", "f", "(Ldv/i;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "Landroid/content/Context;", "d", "Ler/c;", "e", "Lkotlin/jvm/functions/Function0;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8923y2 implements InterfaceC7633o<c>, InterfaceC7689j<c> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> launchPicker;

    /* JADX INFO: renamed from: no.y2$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m29992d2 = {"Lno/y2$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum a {
        FileNotFound,
        PermissionDenied;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC6361a f34022d = C6362b.m27375a(m36580a());
    }

    /* JADX INFO: renamed from: no.y2$b */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lno/y2$b;", BuildConfig.FLAVOR, "Lg/d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "openDocumentLauncher", "Lg/j;", "selectFromPhotoLibraryLauncher", "Landroid/content/Context;", "context", "Ler/c;", "sdkFilesManager", "<init>", "(Lg/d;Lg/d;Landroid/content/Context;Ler/c;)V", "Lno/y2;", "c", "()Lno/y2;", "e", "a", "Lg/d;", "b", "Landroid/content/Context;", "d", "Ler/c;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC5477d<String[]> openDocumentLauncher;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC5477d<C5483j> selectFromPhotoLibraryLauncher;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C4468c sdkFilesManager;

        public b(@NotNull AbstractC5477d<String[]> openDocumentLauncher, @NotNull AbstractC5477d<C5483j> selectFromPhotoLibraryLauncher, @NotNull Context context, @NotNull C4468c sdkFilesManager) {
            Intrinsics.checkNotNullParameter(openDocumentLauncher, "openDocumentLauncher");
            Intrinsics.checkNotNullParameter(selectFromPhotoLibraryLauncher, "selectFromPhotoLibraryLauncher");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
            this.openDocumentLauncher = openDocumentLauncher;
            this.selectFromPhotoLibraryLauncher = selectFromPhotoLibraryLauncher;
            this.context = context;
            this.sdkFilesManager = sdkFilesManager;
        }

        /* JADX INFO: renamed from: d */
        public static final Unit m36583d(b bVar) {
            bVar.openDocumentLauncher.m24957b(new String[]{"image/*", "application/pdf"});
            return Unit.f28062a;
        }

        /* JADX INFO: renamed from: f */
        public static final Unit m36584f(b bVar) {
            bVar.selectFromPhotoLibraryLauncher.m24957b(C5484k.m25008b(C6067f.d.f23346a, 0, false, null, 14, null));
            return Unit.f28062a;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C8923y2 m36585c() {
            return new C8923y2("DocumentPicker", this.context, this.sdkFilesManager, new Function0() { // from class: no.z2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8923y2.b.m36583d(this.f34057a);
                }
            });
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C8923y2 m36586e() {
            return new C8923y2("PhotoLibraryPicker", this.context, this.sdkFilesManager, new Function0() { // from class: no.a3
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8923y2.b.m36584f(this.f33611a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: no.y2$c */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Lno/y2$c;", BuildConfig.FLAVOR, "<init>", "()V", "c", "b", "a", "Lno/y2$c$a;", "Lno/y2$c$b;", "Lno/y2$c$c;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: no.y2$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lno/y2$c$a;", "Lno/y2$c;", "<init>", "()V", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f34027a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: no.y2$c$b, reason: from toString */
        @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Lno/y2$c$b;", "Lno/y2$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "absoluteFilePaths", "Lno/y2$a;", "reason", "<init>", "(Ljava/util/List;Lno/y2$a;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Lno/y2$a;", "getReason", "()Lno/y2$a;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Failure extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<String> absoluteFilePaths;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final a reason;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull List<String> absoluteFilePaths, @NotNull a reason) {
                super(null);
                Intrinsics.checkNotNullParameter(absoluteFilePaths, "absoluteFilePaths");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.absoluteFilePaths = absoluteFilePaths;
                this.reason = reason;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<String> m36587a() {
                return this.absoluteFilePaths;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.m30301c(this.absoluteFilePaths, failure.absoluteFilePaths) && this.reason == failure.reason;
            }

            public int hashCode() {
                return (this.absoluteFilePaths.hashCode() * 31) + this.reason.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(absoluteFilePaths=" + this.absoluteFilePaths + ", reason=" + this.reason + ")";
            }
        }

        /* JADX INFO: renamed from: no.y2$c$c, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lno/y2$c$c;", "Lno/y2$c;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "absoluteFilePaths", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Success extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<String> absoluteFilePaths;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<String> absoluteFilePaths) {
                super(null);
                Intrinsics.checkNotNullParameter(absoluteFilePaths, "absoluteFilePaths");
                this.absoluteFilePaths = absoluteFilePaths;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<String> m36588a() {
                return this.absoluteFilePaths;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m30301c(this.absoluteFilePaths, ((Success) other).absoluteFilePaths);
            }

            public int hashCode() {
                return this.absoluteFilePaths.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(absoluteFilePaths=" + this.absoluteFilePaths + ")";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: no.y2$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lno/y2$c;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentsSelectWorker$run$1", m26366f = "DocumentsSelectWorker.kt", m26367l = {45, 49, 53, 57}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super c>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f34031t;

        /* JADX INFO: renamed from: u */
        public int f34032u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f34033v;

        /* JADX INFO: renamed from: no.y2$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentsSelectWorker$run$1$1", m26366f = "DocumentsSelectWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34035t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8923y2 f34036u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C8923y2 c8923y2, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34036u = c8923y2;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f34036u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f34035t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f34036u.launchPicker.invoke();
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: no.y2$d$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8923y2 f34037a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC3922i<c> f34038b;

            /* JADX WARN: Multi-variable type inference failed */
            public b(C8923y2 c8923y2, InterfaceC3922i<? super c> interfaceC3922i) {
                this.f34037a = c8923y2;
                this.f34038b = interfaceC3922i;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends Uri> list, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objM36579f = this.f34037a.m36579f(this.f34038b, list, interfaceC4681b);
                return objM36579f == C5447c.m24843e() ? objM36579f : Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: no.y2$d$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "Landroid/net/Uri;", "<anonymous>", "(Lav/p0;)Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentsSelectWorker$run$1$documentSelectResult$1", m26366f = "DocumentsSelectWorker.kt", m26367l = {46}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super List<? extends Uri>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34039t;

            public c(InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new c(interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<? extends Uri>> interfaceC4681b) {
                return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f34039t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                C0920v c0920v = new C0920v();
                this.f34039t = 1;
                Object objM20021v = C3924j.m20021v(c0920v, this);
                return objM20021v == objM24843e ? objM24843e : objM20021v;
            }
        }

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = C8923y2.this.new d(interfaceC4681b);
            dVar.f34033v = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            if (r10.m36579f(r0, r2, r9) == r1) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
        
            if (r10.collect(r3, r9) == r1) goto L29;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List list;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f34033v;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34032u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                c cVar = new c(null);
                this.f34033v = interfaceC3922i;
                this.f34032u = 1;
                obj = C0981g3.m5682e(100L, cVar, this);
                if (obj != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i10 == 3) {
                    list = (List) this.f34031t;
                    C13947o.m52701b(obj);
                    C0920v c0920v = new C0920v();
                    b bVar = new b(C8923y2.this, interfaceC3922i);
                    this.f34033v = C6015l.m26378a(interfaceC3922i);
                    this.f34031t = C6015l.m26378a(list);
                    this.f34032u = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                throw new C13933d();
            }
            C13947o.m52701b(obj);
            list = (List) obj;
            if (list != null) {
                C8923y2 c8923y2 = C8923y2.this;
                this.f34033v = C6015l.m26378a(interfaceC3922i);
                this.f34031t = C6015l.m26378a(list);
                this.f34032u = 2;
            } else {
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar = new a(C8923y2.this, null);
                this.f34033v = interfaceC3922i;
                this.f34031t = C6015l.m26378a(list);
                this.f34032u = 3;
                if (C0987i.m5707g(abstractC1015n2M5663c, aVar, this) != objM24843e) {
                    C0920v c0920v2 = new C0920v();
                    b bVar2 = new b(C8923y2.this, interfaceC3922i);
                    this.f34033v = C6015l.m26378a(interfaceC3922i);
                    this.f34031t = C6015l.m26378a(list);
                    this.f34032u = 4;
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super c> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C8923y2(@NotNull String key, @NotNull Context context, @NotNull C4468c sdkFilesManager, @NotNull Function0<Unit> launchPicker) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(launchPicker, "launchPicker");
        this.key = key;
        this.context = context;
        this.sdkFilesManager = sdkFilesManager;
        this.launchPicker = launchPicker;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C8923y2) && Intrinsics.m30301c(this.key, ((C8923y2) otherWorker).key);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C8923y2) && Intrinsics.m30301c(this.key, ((C8923y2) otherWorker).key);
    }

    /* JADX INFO: renamed from: f */
    public final Object m36579f(InterfaceC3922i<? super c> interfaceC3922i, List<? extends Uri> list, InterfaceC4681b<? super Unit> interfaceC4681b) {
        String absolutePath;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ContentResolver contentResolver = this.context.getContentResolver();
        if (list.isEmpty()) {
            Object objEmit = interfaceC3922i.emit(c.a.f34027a, interfaceC4681b);
            return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
        }
        ArrayList arrayList = new ArrayList();
        a aVar = null;
        for (Uri uri : list) {
            try {
                String extensionFromMimeType = singleton.getExtensionFromMimeType(contentResolver.getType(uri));
                C4468c c4468c = this.sdkFilesManager;
                if (extensionFromMimeType == null) {
                    extensionFromMimeType = "jpg";
                }
                File fileM21649e = c4468c.m21649e(extensionFromMimeType);
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    throw new FileNotFoundException();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
                try {
                    C7712b.m31847b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                    try {
                        C7713c.m31849a(inputStreamOpenInputStream, null);
                        C7713c.m31849a(fileOutputStream, null);
                        absolutePath = fileM21649e.getAbsolutePath();
                        if (absolutePath != null) {
                            arrayList.add(absolutePath);
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C7713c.m31849a(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C7713c.m31849a(inputStreamOpenInputStream, th4);
                        throw th5;
                    }
                }
            } catch (FileNotFoundException unused) {
                aVar = a.FileNotFound;
                absolutePath = null;
            } catch (SecurityException unused2) {
                aVar = a.PermissionDenied;
                absolutePath = null;
            }
        }
        if (aVar == null) {
            Object objEmit2 = interfaceC3922i.emit(new c.Success(arrayList), interfaceC4681b);
            if (objEmit2 == C5447c.m24843e()) {
                return objEmit2;
            }
        } else {
            Object objEmit3 = interfaceC3922i.emit(new c.Failure(arrayList, aVar), interfaceC4681b);
            if (objEmit3 == C5447c.m24843e()) {
                return objEmit3;
            }
        }
        return Unit.f28062a;
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<c> run() {
        return C3924j.m20024y(C3924j.m20022w(new d(null)), C0979g1.m5662b());
    }
}
