package p033bq;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import lu.C7713c;
import lu.C7719i;
import lu.C7721k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0985h2;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: bq.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\f*\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J2\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m29992d2 = {"Lbq/b;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "subsystem", "Lbq/a;", "level", "category", "message", BuildConfig.FLAVOR, "i", "(Ljava/lang/String;Lbq/a;Ljava/lang/String;Ljava/lang/String;)V", "j", "(Ljava/lang/String;Lbq/a;Leu/b;)Ljava/lang/Object;", "f", "(Leu/b;)Ljava/lang/Object;", "Ljava/io/File;", "g", "(Ljava/io/File;)V", "h", "(Ljava/lang/String;)Ljava/io/File;", "a", "(Ljava/lang/String;Lbq/a;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Landroid/content/Context;", "Ljava/text/SimpleDateFormat;", "b", "Ljava/text/SimpleDateFormat;", "dateFormat", "Lav/p0;", "c", "Lav/p0;", "coroutineScope", "Lav/l0;", "d", "Lav/l0;", "loggerContext", "e", "Ljava/io/File;", "errorLogsDir", "logger_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1383b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SimpleDateFormat dateFormat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 loggerContext;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final File errorLogsDir;

    /* JADX INFO: renamed from: bq.b$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Ljava/lang/Object;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.logger.Logger$_log$2", m26366f = "Logger.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Object>, Object> {

        /* JADX INFO: renamed from: t */
        public int f5844t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f5846v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f5847w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ EnumC1382a f5848x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f5849y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, EnumC1382a enumC1382a, String str3, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f5846v = str;
            this.f5847w = str2;
            this.f5848x = enumC1382a;
            this.f5849y = str3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1383b.this.new b(this.f5846v, this.f5847w, this.f5848x, this.f5849y, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<Object> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            String str;
            C5447c.m24843e();
            if (this.f5844t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            try {
                File fileM7591h = C1383b.this.m7591h(this.f5846v);
                File parentFile = fileM7591h.getParentFile();
                if (parentFile != null) {
                    C6005b.m26361a(parentFile.mkdirs());
                }
                if (this.f5847w != null) {
                    str = this.f5848x.name() + "," + C1383b.this.dateFormat.format(new Date()) + "," + this.f5847w + "," + this.f5849y + "\n";
                } else {
                    str = this.f5848x.name() + "," + C1383b.this.dateFormat.format(new Date()) + "," + this.f5849y + "\n";
                }
                FileWriter fileWriter = new FileWriter(fileM7591h, true);
                try {
                    Writer writerAppend = fileWriter.append((CharSequence) str);
                    C7713c.m31849a(fileWriter, null);
                    return writerAppend;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileWriter, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
                return Unit.f28062a;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Object> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<Object>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: bq.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.logger.Logger$deleteLogFiles$2", m26366f = "Logger.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f5850t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1383b.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f5850t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (C1383b.this.errorLogsDir.exists()) {
                try {
                    C6005b.m26361a(C7721k.m31877o(C1383b.this.errorLogsDir));
                } catch (SecurityException unused) {
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: bq.b$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.logger.Logger$log$1", m26366f = "Logger.kt", m26367l = {88}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f5852t;

        /* JADX INFO: renamed from: u */
        public int f5853u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f5854v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C1383b f5855w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f5856x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ EnumC1382a f5857y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ String f5858z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, C1383b c1383b, String str2, EnumC1382a enumC1382a, String str3, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f5854v = str;
            this.f5855w = c1383b;
            this.f5856x = str2;
            this.f5857y = enumC1382a;
            this.f5858z = str3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f5854v, this.f5855w, this.f5856x, this.f5857y, this.f5858z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f5853u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                String strM30631N = C7318x.m30631N(this.f5854v, "\n", "\\n", false, 4, null);
                C1383b c1383b = this.f5855w;
                String str = this.f5856x;
                EnumC1382a enumC1382a = this.f5857y;
                String str2 = this.f5858z;
                this.f5852t = C6015l.m26378a(strM30631N);
                this.f5853u = 1;
                if (c1383b.m7588a(str, enumC1382a, str2, strM30631N, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: bq.b$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.logger.Logger$readCsvLogsWith$2", m26366f = "Logger.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super String>, Object> {

        /* JADX INFO: renamed from: t */
        public int f5859t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f5861v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ EnumC1382a f5862w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, EnumC1382a enumC1382a, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f5861v = str;
            this.f5862w = enumC1382a;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m7595p(EnumC1382a enumC1382a, String str, StringBuilder sb2, String str2) {
            String str3;
            List listSplit$default = StringsKt.split$default(str2, new String[]{","}, false, 4, 2, null);
            String str4 = (String) listSplit$default.get(0);
            String str5 = (String) listSplit$default.get(1);
            if (Intrinsics.m30301c(str4, enumC1382a.name())) {
                if (listSplit$default.size() == 4) {
                    str3 = str4 + "," + str5 + "," + ((String) listSplit$default.get(2)) + "," + ((String) listSplit$default.get(3)) + "\n";
                } else if (listSplit$default.size() == 3) {
                    str3 = str4 + "," + str5 + "," + str + "," + ((String) listSplit$default.get(2)) + "\n";
                } else {
                    str3 = BuildConfig.FLAVOR;
                }
                sb2.append(str3);
            }
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1383b.this.new e(this.f5861v, this.f5862w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super String> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f5859t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            try {
                File fileM7591h = C1383b.this.m7591h(this.f5861v);
                if (!fileM7591h.exists()) {
                    return null;
                }
                final StringBuilder sb2 = new StringBuilder();
                final EnumC1382a enumC1382a = this.f5862w;
                final String str = this.f5861v;
                C7719i.m31867e(fileM7591h, null, new Function1() { // from class: bq.c
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C1383b.e.m7595p(enumC1382a, str, sb2, (String) obj2);
                    }
                }, 1, null);
                return sb2.toString();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public C1383b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        this.coroutineScope = C1025q0.m5911a(C0979g1.m5661a().plus(C0985h2.m5687b(null, 1, null)));
        this.loggerContext = AbstractC1003l0.m5815T(C0979g1.m5662b(), 1, null, 2, null);
        this.errorLogsDir = new File(context.getCacheDir(), "error_logs");
    }

    /* JADX INFO: renamed from: a */
    public final Object m7588a(String str, EnumC1382a enumC1382a, String str2, String str3, InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.loggerContext, new b(str, str2, enumC1382a, str3, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Object m7589f(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.loggerContext, new c(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public final void m7590g(File file) {
        if (file.exists()) {
            if (!file.isFile()) {
                return;
            } else {
                file.delete();
            }
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: h */
    public final File m7591h(String subsystem) {
        String strD1 = StringsKt.m30489d1(subsystem, ".", null, 2, null);
        m7590g(this.errorLogsDir);
        return new File(this.errorLogsDir, "persona_log_" + strD1 + ".csv");
    }

    /* JADX INFO: renamed from: i */
    public final void m7592i(@NotNull String subsystem, @NotNull EnumC1382a level, @Nullable String category, @NotNull String message) {
        Intrinsics.checkNotNullParameter(subsystem, "subsystem");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        C0997k.m5804d(this.coroutineScope, null, null, new d(message, this, subsystem, level, category, null), 3, null);
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final Object m7593j(@NotNull String str, @NotNull EnumC1382a enumC1382a, @NotNull InterfaceC4681b<? super String> interfaceC4681b) {
        return C0987i.m5707g(this.loggerContext, new e(str, enumC1382a, null), interfaceC4681b);
    }
}
