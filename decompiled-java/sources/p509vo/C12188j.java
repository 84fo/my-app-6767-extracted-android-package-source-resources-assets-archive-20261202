package p509vo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import aq.C0919u;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import ls.InterfaceC7689j;
import lu.C7712b;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p087dv.C3924j;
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

/* JADX INFO: renamed from: vo.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u001eB/\b\u0007\u0012\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lvo/j;", "Lln/o;", "Lvo/j$a;", "Lls/j;", "Lg/d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "openDocumentLauncher", "Landroid/content/Context;", "context", "Ler/c;", "sdkFilesManager", "<init>", "(Lg/d;Landroid/content/Context;Ler/c;)V", BuildConfig.FLAVOR, "g", "()V", "Landroid/net/Uri;", "file", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "Ldv/h;", "run", "()Ldv/h;", "b", "Lg/d;", "c", "Landroid/content/Context;", "d", "Ler/c;", "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12188j implements InterfaceC7633o<a>, InterfaceC7689j<a> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<String[]> openDocumentLauncher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: vo.j$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Lvo/j$a;", BuildConfig.FLAVOR, "<init>", "()V", "c", "b", "a", "Lvo/j$a$a;", "Lvo/j$a$b;", "Lvo/j$a$c;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: vo.j$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lvo/j$a$a;", "Lvo/j$a;", "<init>", "()V", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14254a extends a {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14254a f44547a = new C14254a();

            public C14254a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: vo.j$a$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lvo/j$a$b;", "Lvo/j$a;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: vo.j$a$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m29992d2 = {"Lvo/j$a$c;", "Lvo/j$a;", BuildConfig.FLAVOR, "absoluteFilePath", "fileName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final String absoluteFilePath;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @Nullable
            public final String fileName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull String absoluteFilePath, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
                this.absoluteFilePath = absoluteFilePath;
                this.fileName = str;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAbsoluteFilePath() {
                return this.absoluteFilePath;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: vo.j$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC3920h<a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f44551a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12188j f44552b;

        /* JADX INFO: renamed from: vo.j$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f44553a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C12188j f44554b;

            /* JADX INFO: renamed from: vo.j$b$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.DocumentSelectWorker$run$$inlined$map$1$2", m26366f = "DocumentSelectWorker.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit")
            public static final class C14255a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public int f44555A;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f44556t;

                /* JADX INFO: renamed from: u */
                public int f44557u;

                /* JADX INFO: renamed from: v */
                public Object f44558v;

                /* JADX INFO: renamed from: x */
                public Object f44560x;

                /* JADX INFO: renamed from: y */
                public Object f44561y;

                /* JADX INFO: renamed from: z */
                public Object f44562z;

                public C14255a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f44556t = obj;
                    this.f44557u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, C12188j c12188j) {
                this.f44553a = interfaceC3922i;
                this.f44554b = c12188j;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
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
                C14255a c14255a;
                Object bVar;
                if (interfaceC4681b instanceof C14255a) {
                    c14255a = (C14255a) interfaceC4681b;
                    int i10 = c14255a.f44557u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14255a.f44557u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14255a = new C14255a(interfaceC4681b);
                    }
                } else {
                    c14255a = new C14255a(interfaceC4681b);
                }
                Object obj2 = c14255a.f44556t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14255a.f44557u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f44553a;
                    Uri uri = (Uri) obj;
                    if (uri != null) {
                        String type = this.f44554b.context.getContentResolver().getType(uri);
                        String strM47202f = this.f44554b.m47202f(uri);
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
                        }
                        C4468c c4468c = this.f44554b.sdkFilesManager;
                        Intrinsics.checkNotNull(extensionFromMimeType);
                        File fileM21649e = c4468c.m21649e(extensionFromMimeType);
                        try {
                            InputStream inputStreamOpenInputStream = this.f44554b.context.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream == null) {
                                bVar = new a.b(new InternalErrorInfo.UnknownErrorInfo("ContentProvider has recently crashed."));
                            } else {
                                FileOutputStream fileOutputStream = new FileOutputStream(fileM21649e);
                                try {
                                    try {
                                        C7712b.m31847b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                                        C7713c.m31849a(inputStreamOpenInputStream, null);
                                        C7713c.m31849a(fileOutputStream, null);
                                        String absolutePath = fileM21649e.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                        bVar = new a.c(absolutePath, strM47202f);
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            C7713c.m31849a(inputStreamOpenInputStream, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        C7713c.m31849a(fileOutputStream, th4);
                                        throw th5;
                                    }
                                }
                            }
                        } catch (FileNotFoundException unused) {
                            bVar = new a.b(new InternalErrorInfo.UnknownErrorInfo("Selected document file not found."));
                        }
                    } else {
                        bVar = a.C14254a.f44547a;
                    }
                    c14255a.f44558v = C6015l.m26378a(obj);
                    c14255a.f44560x = C6015l.m26378a(c14255a);
                    c14255a.f44561y = C6015l.m26378a(obj);
                    c14255a.f44562z = C6015l.m26378a(interfaceC3922i);
                    c14255a.f44555A = 0;
                    c14255a.f44557u = 1;
                    if (interfaceC3922i.emit(bVar, c14255a) == objM24843e) {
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

        public b(InterfaceC3920h interfaceC3920h, C12188j c12188j) {
            this.f44551a = interfaceC3920h;
            this.f44552b = c12188j;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super a> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f44551a.collect(new a(interfaceC3922i, this.f44552b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    public C12188j(@NotNull AbstractC5477d<String[]> openDocumentLauncher, @NotNull Context context, @NotNull C4468c sdkFilesManager) {
        Intrinsics.checkNotNullParameter(openDocumentLauncher, "openDocumentLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.openDocumentLauncher = openDocumentLauncher;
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

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m47202f(@NotNull Uri file) {
        Intrinsics.checkNotNullParameter(file, "file");
        Cursor cursorQuery = this.context.getContentResolver().query(file, null, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        String string = cursorQuery != null ? cursorQuery.getString(Math.max(cursorQuery.getColumnIndex("_display_name"), 0)) : null;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    /* JADX INFO: renamed from: g */
    public final void m47203g() {
        this.openDocumentLauncher.m24957b(new String[]{"image/*", "application/pdf"});
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<a> run() {
        return C3924j.m20024y(new b(new C0919u(), this), C0979g1.m5662b());
    }
}
