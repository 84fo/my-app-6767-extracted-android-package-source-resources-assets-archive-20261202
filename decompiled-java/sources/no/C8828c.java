package no;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import aq.C0891a0;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p277ln.InterfaceC7633o;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: no.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u001b\u0015B)\b\u0007\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Lno/c;", "Lln/o;", "Lno/c$b;", "Lls/j;", "Lg/d;", "Landroid/net/Uri;", "pictureLauncher", "Landroid/content/Context;", "context", "Ler/c;", "sdkFilesManager", "<init>", "(Lg/d;Landroid/content/Context;Ler/c;)V", BuildConfig.FLAVOR, "errorMessage", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;)Z", "Ldv/h;", "run", "()Ldv/h;", "b", "Lg/d;", "c", "Landroid/content/Context;", "d", "Ler/c;", "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8828c implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<Uri> pictureLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: no.c$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lno/c$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lno/c$b$a;", "Lno/c$b$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: no.c$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lno/c$b$a;", "Lno/c$b;", "<init>", "()V", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f33624a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: no.c$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lno/c$b$b;", "Lno/c$b;", BuildConfig.FLAVOR, "absoluteFilePath", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14180b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final String absoluteFilePath;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14180b(@NotNull String absoluteFilePath) {
                super(null);
                Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
                this.absoluteFilePath = absoluteFilePath;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAbsoluteFilePath() {
                return this.absoluteFilePath;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: no.c$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC3920h<b> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f33626a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8828c f33627b;

        /* JADX INFO: renamed from: no.c$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f33628a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8828c f33629b;

            /* JADX INFO: renamed from: no.c$c$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.DocumentCameraWorker$run$$inlined$map$1$2", m26366f = "DocumentCameraWorker.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit")
            public static final class C14181a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public int f33630A;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f33631t;

                /* JADX INFO: renamed from: u */
                public int f33632u;

                /* JADX INFO: renamed from: v */
                public Object f33633v;

                /* JADX INFO: renamed from: x */
                public Object f33635x;

                /* JADX INFO: renamed from: y */
                public Object f33636y;

                /* JADX INFO: renamed from: z */
                public Object f33637z;

                public C14181a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f33631t = obj;
                    this.f33632u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, C8828c c8828c) {
                this.f33628a = interfaceC3922i;
                this.f33629b = c8828c;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                C14181a c14181a;
                b c14180b;
                if (interfaceC4681b instanceof C14181a) {
                    c14181a = (C14181a) interfaceC4681b;
                    int i10 = c14181a.f33632u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14181a.f33632u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14181a = new C14181a(interfaceC4681b);
                    }
                } else {
                    c14181a = new C14181a(interfaceC4681b);
                }
                Object obj2 = c14181a.f33631t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14181a.f33632u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f33628a;
                    if (((Boolean) obj).booleanValue()) {
                        File fileM21650f = this.f33629b.sdkFilesManager.m21650f("document_camera_photo.jpg");
                        File fileM21649e = this.f33629b.sdkFilesManager.m21649e("jpg");
                        if (fileM21650f.renameTo(fileM21649e)) {
                            String absolutePath = fileM21649e.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            c14180b = new b.C14180b(absolutePath);
                        } else {
                            c14180b = b.a.f33624a;
                        }
                    } else {
                        c14180b = b.a.f33624a;
                    }
                    c14181a.f33633v = C6015l.m26378a(obj);
                    c14181a.f33635x = C6015l.m26378a(c14181a);
                    c14181a.f33636y = C6015l.m26378a(obj);
                    c14181a.f33637z = C6015l.m26378a(interfaceC3922i);
                    c14181a.f33630A = 0;
                    c14181a.f33632u = 1;
                    if (interfaceC3922i.emit(c14180b, c14181a) == objM24843e) {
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

        public c(InterfaceC3920h interfaceC3920h, C8828c c8828c) {
            this.f33626a = interfaceC3920h;
            this.f33627b = c8828c;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f33626a.collect(new a(interfaceC3922i, this.f33627b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    public C8828c(@NotNull AbstractC5477d<Uri> pictureLauncher, @NotNull Context context, @NotNull C4468c sdkFilesManager) {
        Intrinsics.checkNotNullParameter(pictureLauncher, "pictureLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.pictureLauncher = pictureLauncher;
        this.context = context;
        this.sdkFilesManager = sdkFilesManager;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> interfaceC7633o) {
        return InterfaceC7633o.b.m31579a(this, interfaceC7633o);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m36222e(@NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        try {
            Context context = this.context;
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".persona.provider", this.sdkFilesManager.m21650f("document_camera_photo.jpg"));
            AbstractC5477d<Uri> abstractC5477d = this.pictureLauncher;
            Intrinsics.checkNotNull(uriForFile);
            abstractC5477d.m24957b(uriForFile);
            return true;
        } catch (IllegalArgumentException unused) {
            Toast.makeText(this.context, errorMessage, 0).show();
            return false;
        }
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return new c(new C0891a0(), this);
    }
}
