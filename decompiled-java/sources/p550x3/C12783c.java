package p550x3;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p463tu.InterfaceC11563a;
import p468u3.InterfaceC11606g;
import p468u3.InterfaceC11610i;
import p496v3.C11974b;
import p575xu.InterfaceC12978l;
import p581y3.AbstractC13047f;
import p581y3.C13046e;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x3.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R,\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m29992d2 = {"Lx3/c;", "Ltu/a;", "Landroid/content/Context;", "Lu3/i;", "Ly3/f;", BuildConfig.FLAVOR, "name", "Lv3/b;", "corruptionHandler", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lu3/g;", "produceMigrations", "Lav/p0;", "scope", "<init>", "(Ljava/lang/String;Lv3/b;Lkotlin/jvm/functions/Function1;Lav/p0;)V", "thisRef", "Lxu/l;", "property", "b", "(Landroid/content/Context;Lxu/l;)Lu3/i;", "a", "Ljava/lang/String;", "Lv3/b;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Lav/p0;", BuildConfig.FLAVOR, "e", "Ljava/lang/Object;", "lock", "f", "Lu3/i;", "INSTANCE", "datastore-preferences_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C12783c implements InterfaceC11563a<Context, InterfaceC11610i<AbstractC13047f>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final C11974b<AbstractC13047f> corruptionHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, List<InterfaceC11606g<AbstractC13047f>>> produceMigrations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public volatile InterfaceC11610i<AbstractC13047f> INSTANCE;

    /* JADX INFO: renamed from: x3.c$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {"Ljava/io/File;", "b", "()Ljava/io/File;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function0<File> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f46441i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12783c f46442j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, C12783c c12783c) {
            super(0);
            this.f46441i = context;
            this.f46442j = c12783c;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context applicationContext = this.f46441i;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return C12782b.m48599a(applicationContext, this.f46442j.name);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12783c(@NotNull String name, @Nullable C11974b<AbstractC13047f> c11974b, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC11606g<AbstractC13047f>>> produceMigrations, @NotNull InterfaceC1021p0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.name = name;
        this.corruptionHandler = c11974b;
        this.produceMigrations = produceMigrations;
        this.scope = scope;
        this.lock = new Object();
    }

    @Override // p463tu.InterfaceC11563a
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC11610i<AbstractC13047f> getValue(@NotNull Context thisRef, @NotNull InterfaceC12978l<?> property) {
        InterfaceC11610i<AbstractC13047f> interfaceC11610i;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC11610i<AbstractC13047f> interfaceC11610i2 = this.INSTANCE;
        if (interfaceC11610i2 != null) {
            return interfaceC11610i2;
        }
        synchronized (this.lock) {
            try {
                if (this.INSTANCE == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    C13046e c13046e = C13046e.f47793a;
                    C11974b<AbstractC13047f> c11974b = this.corruptionHandler;
                    Function1<Context, List<InterfaceC11606g<AbstractC13047f>>> function1 = this.produceMigrations;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.INSTANCE = c13046e.m49844b(c11974b, function1.invoke(applicationContext), this.scope, new a(applicationContext, this));
                }
                interfaceC11610i = this.INSTANCE;
                Intrinsics.checkNotNull(interfaceC11610i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return interfaceC11610i;
    }
}
