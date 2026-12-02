package p582y4;

import android.database.SQLException;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.CoroutineName;
import p019av.InterfaceC1021p0;
import p067d5.C3557a;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p149g5.C5638a;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p612z4.C13656a;
import p634zt.C13933d;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: y4.l0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 !2\u00020\u0001:\u00018Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0018\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J9\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000bH\u0000¢\u0006\u0004\b(\u0010)J1\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t\u0012\u0004\u0012\u00020$0*2\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\tH\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u000fH\u0080@¢\u0006\u0004\b0\u0010\u001dJ/\u00104\u001a\u00020\u000f2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u000f012\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f01H\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010\u0010\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u00060Nj\u0002`O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010PR(\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000b018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010W¨\u0006Y"}, m29992d2 = {"Ly4/l0;", BuildConfig.FLAVOR, "Ly4/u;", "database", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "shadowTablesMap", BuildConfig.FLAVOR, "viewTables", BuildConfig.FLAVOR, "tableNames", BuildConfig.FLAVOR, "useTempTable", "Lkotlin/Function1;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "onInvalidatedTablesIds", "<init>", "(Ly4/u;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "names", "t", "([Ljava/lang/String;)[Ljava/lang/String;", "Ly4/m;", "connection", "tableId", "v", "(Ly4/m;ILeu/b;)Ljava/lang/Object;", "w", "n", "(Leu/b;)Ljava/lang/Object;", "j", "(Ly4/m;Leu/b;)Ljava/lang/Object;", "Lg5/b;", "l", "(Lg5/b;)V", "resolvedTableNames", BuildConfig.FLAVOR, "tableIds", "emitInitialState", "Ldv/h;", "m", "([Ljava/lang/String;[IZ)Ldv/h;", "Lkotlin/Pair;", "y", "([Ljava/lang/String;)Lkotlin/Pair;", "p", "([I)Z", "q", "x", "Lkotlin/Function0;", "onRefreshScheduled", "onRefreshCompleted", "r", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "s", "()V", "a", "Ly4/u;", "b", "Ljava/util/Map;", "c", "d", "Z", "e", "Lkotlin/jvm/functions/Function1;", "f", "tableIdLookup", "g", "[Ljava/lang/String;", "tablesNames", "Ly4/k;", "h", "Ly4/k;", "observedTableStates", "Ly4/l;", "i", "Ly4/l;", "observedTableVersions", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "k", "Lkotlin/jvm/functions/Function0;", "getOnAllowRefresh$room_runtime", "()Lkotlin/jvm/functions/Function0;", "u", "(Lkotlin/jvm/functions/Function0;)V", "onAllowRefresh", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13075l0 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    @NotNull
    public static final String[] f47876m = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC13084u database;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> shadowTablesMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Set<String>> viewTables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean useTempTable;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<Set<Integer>, Unit> onInvalidatedTablesIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Integer> tableIdLookup;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String[] tablesNames;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C13072k observedTableStates;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C13074l observedTableVersions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean pendingRefresh;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> onAllowRefresh;

    /* JADX INFO: renamed from: y4.l0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0014"}, m29992d2 = {"Ly4/l0$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "tableName", "triggerType", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "Ljava/lang/String;", "TABLE_ID_COLUMN_NAME", "INVALIDATED_COLUMN_NAME", "CREATE_TRACKING_TABLE_SQL", "DROP_TRACKING_TABLE_SQL", "SELECT_UPDATED_TABLES_SQL", "RESET_UPDATED_TABLES_SQL", "room-runtime"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public final String m49963b(String tableName, String triggerType) {
            return "room_table_modification_trigger_" + tableName + '_' + triggerType;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: y4.l0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker", m26366f = "InvalidationTracker.kt", m26367l = {445, 453}, m26368m = "checkInvalidatedTables")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f47888t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47889u;

        /* JADX INFO: renamed from: w */
        public int f47891w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47889u = obj;
            this.f47891w |= Integer.MIN_VALUE;
            return C13075l0.this.m49948j(null, this);
        }
    }

    /* JADX INFO: renamed from: y4.l0$c */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Ldv/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", m26366f = "InvalidationTracker.kt", m26367l = {239, 239, 243}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super Set<? extends String>>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47892t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47893u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ int[] f47895w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f47896x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String[] f47897y;

        /* JADX INFO: renamed from: y4.l0$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", m26366f = "InvalidationTracker.kt", m26367l = {239}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f47898t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C13075l0 f47899u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13075l0 c13075l0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f47899u = c13075l0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f47899u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f47898t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C13075l0 c13075l0 = this.f47899u;
                    this.f47898t = 1;
                    if (c13075l0.m49960x(this) == objM24843e) {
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

        /* JADX INFO: renamed from: y4.l0$c$b */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class b<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C7250c0<int[]> f47900a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ boolean f47901b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC3922i<Set<String>> f47902c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ String[] f47903d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int[] f47904e;

            /* JADX INFO: renamed from: y4.l0$c$b$a */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", m26366f = "InvalidationTracker.kt", m26367l = {247, Barcode.FORMAT_QR_CODE}, m26368m = "emit")
            public static final class a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public Object f47905t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f47906u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ b<T> f47907v;

                /* JADX INFO: renamed from: w */
                public int f47908w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(b<? super T> bVar, InterfaceC4681b<? super a> interfaceC4681b) {
                    super(interfaceC4681b);
                    this.f47907v = bVar;
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f47906u = obj;
                    this.f47908w |= Integer.MIN_VALUE;
                    return this.f47907v.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public b(C7250c0<int[]> c7250c0, boolean z10, InterfaceC3922i<? super Set<String>> interfaceC3922i, String[] strArr, int[] iArr) {
                this.f47900a = c7250c0;
                this.f47901b = z10;
                this.f47902c = interfaceC3922i;
                this.f47903d = strArr;
                this.f47904e = iArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
            
                if (r14.emit(r2, r0) == r1) goto L37;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
            
                return r1;
             */
            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(int[] iArr, InterfaceC4681b<? super Unit> interfaceC4681b) {
                a aVar;
                Object obj;
                if (interfaceC4681b instanceof a) {
                    aVar = (a) interfaceC4681b;
                    int i10 = aVar.f47908w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aVar.f47908w = i10 - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(this, interfaceC4681b);
                    }
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
                Object obj2 = aVar.f47906u;
                Object objM24843e = C5447c.m24843e();
                int i11 = aVar.f47908w;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    C7250c0<int[]> c7250c0 = this.f47900a;
                    if (c7250c0.f28156a == null) {
                        obj = iArr;
                        if (this.f47901b) {
                            InterfaceC3922i<Set<String>> interfaceC3922i = this.f47902c;
                            Set<String> setM30193m0 = C7214m.m30193m0(this.f47903d);
                            aVar.f47905t = iArr;
                            aVar.f47908w = 1;
                            obj = iArr;
                        }
                    } else {
                        String[] strArr = this.f47903d;
                        int[] iArr2 = this.f47904e;
                        ArrayList arrayList = new ArrayList();
                        int length = strArr.length;
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < length) {
                            String str = strArr[i12];
                            int i14 = i13 + 1;
                            int[] iArr3 = c7250c0.f28156a;
                            if (iArr3 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            int i15 = iArr2[i13];
                            if (iArr3[i15] != iArr[i15]) {
                                arrayList.add(str);
                            }
                            i12++;
                            i13 = i14;
                        }
                        obj = iArr;
                        if (!arrayList.isEmpty()) {
                            InterfaceC3922i<Set<String>> interfaceC3922i2 = this.f47902c;
                            Set<String> setQ0 = CollectionsKt.m30018Q0(arrayList);
                            aVar.f47905t = iArr;
                            aVar.f47908w = 2;
                            obj = iArr;
                        }
                    }
                } else {
                    if (i11 != 1 && i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = (T) ((int[]) aVar.f47905t);
                    C13947o.m52701b(obj2);
                    obj = obj3;
                }
                this.f47900a.f28156a = (T) obj;
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int[] iArr, boolean z10, String[] strArr, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47895w = iArr;
            this.f47896x = z10;
            this.f47897y = strArr;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C13075l0.this.new c(this.f47895w, this.f47896x, this.f47897y, interfaceC4681b);
            cVar.f47893u = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (p019av.C0987i.m5707g((p638kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
        
            if (r12.m49935a(r4, r11) == r0) goto L28;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i;
            InterfaceC3922i interfaceC3922i2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47892t;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC3922i2 = (InterfaceC3922i) this.f47893u;
                        C13947o.m52701b(obj);
                    } else if (i10 == 2) {
                        interfaceC3922i2 = (InterfaceC3922i) this.f47893u;
                        C13947o.m52701b(obj);
                        interfaceC3922i = interfaceC3922i2;
                        C7250c0 c7250c0 = new C7250c0();
                        C13074l c13074l = C13075l0.this.observedTableVersions;
                        b bVar = new b(c7250c0, this.f47896x, interfaceC3922i, this.f47897y, this.f47895w);
                        this.f47893u = null;
                        this.f47892t = 3;
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    throw new C13933d();
                }
                C13947o.m52701b(obj);
                InterfaceC3922i interfaceC3922i3 = (InterfaceC3922i) this.f47893u;
                if (C13075l0.this.observedTableStates.m49931i(this.f47895w)) {
                    AbstractC13084u abstractC13084u = C13075l0.this.database;
                    this.f47893u = interfaceC3922i3;
                    this.f47892t = 1;
                    Object objM18989b = C3557a.m18989b(abstractC13084u, false, this);
                    if (objM18989b != objM24843e) {
                        interfaceC3922i2 = interfaceC3922i3;
                        obj = objM18989b;
                    }
                } else {
                    interfaceC3922i = interfaceC3922i3;
                    C7250c0 c7250c1 = new C7250c0();
                    C13074l c13074l2 = C13075l0.this.observedTableVersions;
                    b bVar2 = new b(c7250c1, this.f47896x, interfaceC3922i, this.f47897y, this.f47895w);
                    this.f47893u = null;
                    this.f47892t = 3;
                }
                return objM24843e;
                a aVar = new a(C13075l0.this, null);
                this.f47893u = interfaceC3922i2;
                this.f47892t = 2;
            } catch (Throwable th2) {
                C13075l0.this.observedTableStates.m49932j(this.f47895w);
                throw th2;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super Set<String>> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: y4.l0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker", m26366f = "InvalidationTracker.kt", m26367l = {417}, m26368m = "notifyInvalidation")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f47909t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47910u;

        /* JADX INFO: renamed from: w */
        public int f47912w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47910u = obj;
            this.f47912w |= Integer.MIN_VALUE;
            return C13075l0.this.m49951n(this);
        }
    }

    /* JADX INFO: renamed from: y4.l0$e */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Ly4/g0;", "connection", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ly4/g0;)Ljava/util/Set;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", m26366f = "InvalidationTracker.kt", m26367l = {418, 425}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super Set<? extends Integer>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47913t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47914u;

        /* JADX INFO: renamed from: y4.l0$e$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ly4/f0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ly4/f0;)Ljava/util/Set;"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1", m26366f = "InvalidationTracker.kt", m26367l = {426}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC13063f0<Set<? extends Integer>>, InterfaceC4681b<? super Set<? extends Integer>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f47916t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f47917u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C13075l0 f47918v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13075l0 c13075l0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f47918v = c13075l0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f47918v, interfaceC4681b);
                aVar.f47917u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f47916t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                InterfaceC13063f0 interfaceC13063f0 = (InterfaceC13063f0) this.f47917u;
                C13075l0 c13075l0 = this.f47918v;
                this.f47916t = 1;
                Object objM49948j = c13075l0.m49948j(interfaceC13063f0, this);
                return objM49948j == objM24843e ? objM24843e : objM49948j;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC13063f0<Set<Integer>> interfaceC13063f0, InterfaceC4681b<? super Set<Integer>> interfaceC4681b) {
                return ((a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            e eVar = C13075l0.this.new e(interfaceC4681b);
            eVar.f47914u = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            if (r7 == r0) goto L20;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC13065g0 interfaceC13065g0;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47913t;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC13065g0 = (InterfaceC13065g0) this.f47914u;
                        C13947o.m52701b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return (Set) obj;
                }
                C13947o.m52701b(obj);
                interfaceC13065g0 = (InterfaceC13065g0) this.f47914u;
                this.f47914u = interfaceC13065g0;
                this.f47913t = 1;
                obj = interfaceC13065g0.mo241b(this);
                if (obj != objM24843e) {
                }
                return objM24843e;
                if (((Boolean) obj).booleanValue()) {
                    return C7223q0.m30231d();
                }
                InterfaceC13065g0.a aVar = InterfaceC13065g0.a.IMMEDIATE;
                a aVar2 = new a(C13075l0.this, null);
                this.f47914u = null;
                this.f47913t = 2;
                obj = interfaceC13065g0.mo242c(aVar, aVar2, this);
            } catch (SQLException unused) {
                return C7223q0.m30231d();
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super Set<Integer>> interfaceC4681b) {
            return ((e) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: y4.l0$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3", m26366f = "InvalidationTracker.kt", m26367l = {394}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47919t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function0<Unit> f47921v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Unit> function0, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47921v = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C13075l0.this.new f(this.f47921v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47919t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C13075l0 c13075l0 = C13075l0.this;
                    this.f47919t = 1;
                    obj = c13075l0.m49951n(this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                this.f47921v.invoke();
                return Unit.f28062a;
            } catch (Throwable th2) {
                this.f47921v.invoke();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y4.l0$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker", m26366f = "InvalidationTracker.kt", m26367l = {328, 333}, m26368m = "startTrackingTable")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f47923B;

        /* JADX INFO: renamed from: t */
        public Object f47924t;

        /* JADX INFO: renamed from: u */
        public Object f47925u;

        /* JADX INFO: renamed from: v */
        public Object f47926v;

        /* JADX INFO: renamed from: w */
        public int f47927w;

        /* JADX INFO: renamed from: x */
        public int f47928x;

        /* JADX INFO: renamed from: y */
        public int f47929y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f47930z;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47930z = obj;
            this.f47923B |= Integer.MIN_VALUE;
            return C13075l0.this.m49958v(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: y4.l0$h */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker", m26366f = "InvalidationTracker.kt", m26367l = {347}, m26368m = "stopTrackingTable")
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f47931A;

        /* JADX INFO: renamed from: t */
        public Object f47932t;

        /* JADX INFO: renamed from: u */
        public Object f47933u;

        /* JADX INFO: renamed from: v */
        public Object f47934v;

        /* JADX INFO: renamed from: w */
        public int f47935w;

        /* JADX INFO: renamed from: x */
        public int f47936x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f47937y;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47937y = obj;
            this.f47931A |= Integer.MIN_VALUE;
            return C13075l0.this.m49959w(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: y4.l0$i */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker", m26366f = "InvalidationTracker.kt", m26367l = {306}, m26368m = "syncTriggers$room_runtime")
    public static final class i extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f47939t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47940u;

        /* JADX INFO: renamed from: w */
        public int f47942w;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f47940u = obj;
            this.f47942w |= Integer.MIN_VALUE;
            return C13075l0.this.m49960x(this);
        }
    }

    /* JADX INFO: renamed from: y4.l0$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ly4/g0;", "connection", BuildConfig.FLAVOR, "<anonymous>", "(Ly4/g0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", m26366f = "InvalidationTracker.kt", m26367l = {307, 314}, m26368m = "invokeSuspend")
    public static final class j extends AbstractC6016m implements Function2<InterfaceC13065g0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f47943t;

        /* JADX INFO: renamed from: u */
        public int f47944u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f47945v;

        /* JADX INFO: renamed from: y4.l0$j$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Ly4/f0;", BuildConfig.FLAVOR, "<anonymous>", "(Ly4/f0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1", m26366f = "InvalidationTracker.kt", m26367l = {318, 319}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC13063f0<Unit>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ C13072k.a[] f47947A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ C13075l0 f47948B;

            /* JADX INFO: renamed from: C */
            public final /* synthetic */ InterfaceC13065g0 f47949C;

            /* JADX INFO: renamed from: t */
            public Object f47950t;

            /* JADX INFO: renamed from: u */
            public Object f47951u;

            /* JADX INFO: renamed from: v */
            public Object f47952v;

            /* JADX INFO: renamed from: w */
            public int f47953w;

            /* JADX INFO: renamed from: x */
            public int f47954x;

            /* JADX INFO: renamed from: y */
            public int f47955y;

            /* JADX INFO: renamed from: z */
            public int f47956z;

            /* JADX INFO: renamed from: y4.l0$j$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            public static final /* synthetic */ class C14277a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f47957a;

                static {
                    int[] iArr = new int[C13072k.a.values().length];
                    try {
                        iArr[C13072k.a.NO_OP.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C13072k.a.ADD.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C13072k.a.REMOVE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f47957a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C13072k.a[] aVarArr, C13075l0 c13075l0, InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f47947A = aVarArr;
                this.f47948B = c13075l0;
                this.f47949C = interfaceC13065g0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f47947A, this.f47948B, this.f47949C, interfaceC4681b);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003e  */
            /* JADX WARN: Code duplicated, block: B:26:0x0086  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0086 -> B:27:0x0087). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // gu.AbstractC6004a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = p140fu.C5447c.m24843e()
                    int r1 = r11.f47956z
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2c
                    if (r1 == r3) goto Le
                    if (r1 != r2) goto L24
                Le:
                    int r1 = r11.f47955y
                    int r4 = r11.f47954x
                    int r5 = r11.f47953w
                    java.lang.Object r6 = r11.f47952v
                    y4.g0 r6 = (p582y4.InterfaceC13065g0) r6
                    java.lang.Object r7 = r11.f47951u
                    y4.l0 r7 = (p582y4.C13075l0) r7
                    java.lang.Object r8 = r11.f47950t
                    y4.k$a[] r8 = (p582y4.C13072k.a[]) r8
                    p634zt.C13947o.m52701b(r12)
                    goto L68
                L24:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L2c:
                    p634zt.C13947o.m52701b(r12)
                    y4.k$a[] r12 = r11.f47947A
                    y4.l0 r1 = r11.f47948B
                    y4.g0 r4 = r11.f47949C
                    int r5 = r12.length
                    r6 = 0
                    r8 = r12
                    r7 = r1
                    r12 = r4
                    r1 = r5
                    r4 = r6
                L3c:
                    if (r4 >= r1) goto L89
                    r5 = r8[r4]
                    int r9 = r6 + 1
                    int[] r10 = p582y4.C13075l0.j.a.C14277a.f47957a
                    int r5 = r5.ordinal()
                    r5 = r10[r5]
                    if (r5 == r3) goto L86
                    if (r5 == r2) goto L71
                    r10 = 3
                    if (r5 != r10) goto L6b
                    r11.f47950t = r8
                    r11.f47951u = r7
                    r11.f47952v = r12
                    r11.f47953w = r9
                    r11.f47954x = r4
                    r11.f47955y = r1
                    r11.f47956z = r2
                    java.lang.Object r5 = p582y4.C13075l0.m49945i(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                    goto L85
                L66:
                    r6 = r12
                    r5 = r9
                L68:
                    r12 = r6
                    r6 = r5
                    goto L87
                L6b:
                    zt.l r12 = new zt.l
                    r12.<init>()
                    throw r12
                L71:
                    r11.f47950t = r8
                    r11.f47951u = r7
                    r11.f47952v = r12
                    r11.f47953w = r9
                    r11.f47954x = r4
                    r11.f47955y = r1
                    r11.f47956z = r3
                    java.lang.Object r5 = p582y4.C13075l0.m49944h(r7, r12, r6, r11)
                    if (r5 != r0) goto L66
                L85:
                    return r0
                L86:
                    r6 = r9
                L87:
                    int r4 = r4 + r3
                    goto L3c
                L89:
                    kotlin.Unit r12 = p638kotlin.Unit.f28062a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: p582y4.C13075l0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC13063f0<Unit> interfaceC13063f0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC13063f0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public j(InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            j jVar = C13075l0.this.new j(interfaceC4681b);
            jVar.f47945v = obj;
            return jVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0073  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC13065g0 interfaceC13065g0;
            Object objMo241b;
            C13072k c13072k;
            ReentrantLock reentrantLock;
            C13072k.a[] aVarArr;
            C13072k.a aVar;
            C13072k c13072k2;
            ReentrantLock reentrantLock2;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47944u;
            boolean z10 = true;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                interfaceC13065g0 = (InterfaceC13065g0) this.f47945v;
                this.f47945v = interfaceC13065g0;
                this.f47944u = 1;
                objMo241b = interfaceC13065g0.mo241b(this);
                if (objMo241b != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                reentrantLock2 = (ReentrantLock) this.f47943t;
                c13072k2 = (C13072k) this.f47945v;
                try {
                    C13947o.m52701b(obj);
                    reentrantLock = reentrantLock2;
                    c13072k = c13072k2;
                    c13072k.inProgressSync = false;
                    Unit unit = Unit.f28062a;
                    reentrantLock.unlock();
                    return Unit.f28062a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        c13072k2.inProgressSync = false;
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                        reentrantLock = reentrantLock2;
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
            interfaceC13065g0 = (InterfaceC13065g0) this.f47945v;
            C13947o.m52701b(obj);
            objMo241b = obj;
            if (((Boolean) objMo241b).booleanValue()) {
                return Unit.f28062a;
            }
            c13072k = C13075l0.this.observedTableStates;
            C13075l0 c13075l0 = C13075l0.this;
            reentrantLock = c13072k.onSyncLock;
            reentrantLock.lock();
            try {
                c13072k.inProgressSync = true;
                ReentrantLock reentrantLock3 = c13072k.lock;
                reentrantLock3.lock();
                try {
                    if (c13072k.needsSync) {
                        c13072k.needsSync = false;
                        int length = c13072k.tableObserversCount.length;
                        aVarArr = new C13072k.a[length];
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 < length) {
                            boolean z12 = c13072k.tableObserversCount[i11] > 0 ? z10 : false;
                            if (z12 != c13072k.tableObservedState[i11]) {
                                c13072k.tableObservedState[i11] = z12;
                                aVar = z12 ? C13072k.a.ADD : C13072k.a.REMOVE;
                                z11 = true;
                            } else {
                                aVar = C13072k.a.NO_OP;
                            }
                            aVarArr[i11] = aVar;
                            i11++;
                            z10 = true;
                        }
                        if (!z11) {
                            aVarArr = null;
                        }
                    } else {
                        aVarArr = null;
                    }
                    reentrantLock3.unlock();
                    if (aVarArr != null) {
                        try {
                            if (aVarArr.length != 0) {
                                InterfaceC13065g0.a aVar2 = InterfaceC13065g0.a.IMMEDIATE;
                                a aVar3 = new a(aVarArr, c13075l0, interfaceC13065g0, null);
                                this.f47945v = c13072k;
                                this.f47943t = reentrantLock;
                                this.f47944u = 2;
                                if (interfaceC13065g0.mo242c(aVar2, aVar3, this) != objM24843e) {
                                    c13072k2 = c13072k;
                                    reentrantLock2 = reentrantLock;
                                    reentrantLock = reentrantLock2;
                                    c13072k = c13072k2;
                                }
                                return objM24843e;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c13072k2 = c13072k;
                            reentrantLock2 = reentrantLock;
                            c13072k2.inProgressSync = false;
                            throw th;
                        }
                    }
                    c13072k.inProgressSync = false;
                    Unit unit2 = Unit.f28062a;
                    reentrantLock.unlock();
                    return Unit.f28062a;
                } catch (Throwable th5) {
                    reentrantLock3.unlock();
                    throw th5;
                }
            } catch (Throwable th6) {
                th = th6;
                reentrantLock.unlock();
                throw th;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC13065g0 interfaceC13065g0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC13065g0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13075l0(@NotNull AbstractC13084u database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, ? extends Set<String>> viewTables, @NotNull String[] tableNames, boolean z10, @NotNull Function1<? super Set<Integer>, Unit> onInvalidatedTablesIds) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(onInvalidatedTablesIds, "onInvalidatedTablesIds");
        this.database = database;
        this.shadowTablesMap = shadowTablesMap;
        this.viewTables = viewTables;
        this.useTempTable = z10;
        this.onInvalidatedTablesIds = onInvalidatedTablesIds;
        this.pendingRefresh = new AtomicBoolean(false);
        this.onAllowRefresh = new Function0() { // from class: y4.k0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C13075l0.m49947o());
            }
        };
        this.tableIdLookup = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            this.tableIdLookup.put(lowerCase2, Integer.valueOf(i10));
            String str2 = this.shadowTablesMap.get(tableNames[i10]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.tablesNames = strArr;
        for (Map.Entry<String, String> entry : this.shadowTablesMap.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = value.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (this.tableIdLookup.containsKey(lowerCase3)) {
                String lowerCase4 = entry.getKey().toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                Map<String, Integer> map = this.tableIdLookup;
                map.put(lowerCase4, (Integer) C7211k0.m30118k(map, lowerCase3));
            }
        }
        this.observedTableStates = new C13072k(this.tablesNames.length);
        this.observedTableVersions = new C13074l(this.tablesNames.length);
    }

    /* JADX INFO: renamed from: k */
    public static final Set m49946k(InterfaceC5641d statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        Set setM30226b = C7221p0.m30226b();
        while (statement.mo233n3()) {
            setM30226b.add(Integer.valueOf((int) statement.getLong(0)));
        }
        return C7221p0.m30225a(setM30226b);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m49947o() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m49948j(InterfaceC13076m interfaceC13076m, InterfaceC4681b<? super Set<Integer>> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f47891w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f47891w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objMo240a = bVar.f47889u;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f47891w;
        if (i11 == 0) {
            C13947o.m52701b(objMo240a);
            Function1 function1 = new Function1() { // from class: y4.j0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13075l0.m49946k((InterfaceC5641d) obj);
                }
            };
            bVar.f47888t = interfaceC13076m;
            bVar.f47891w = 1;
            objMo240a = interfaceC13076m.mo240a("SELECT * FROM room_table_modification_log WHERE invalidated = 1", function1, bVar);
            if (objMo240a != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set set = (Set) bVar.f47888t;
            C13947o.m52701b(objMo240a);
            return set;
        }
        interfaceC13076m = (InterfaceC13076m) bVar.f47888t;
        C13947o.m52701b(objMo240a);
        Set set2 = (Set) objMo240a;
        if (!set2.isEmpty()) {
            bVar.f47888t = set2;
            bVar.f47891w = 2;
            if (C13069i0.m49921b(interfaceC13076m, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", bVar) == objM24843e) {
                return objM24843e;
            }
        }
        return set2;
    }

    /* JADX INFO: renamed from: l */
    public final void m49949l(@NotNull InterfaceC5639b connection) throws Exception {
        Intrinsics.checkNotNullParameter(connection, "connection");
        InterfaceC5641d interfaceC5641dMo225w3 = connection.mo225w3("PRAGMA query_only");
        try {
            interfaceC5641dMo225w3.mo233n3();
            boolean zMo231d2 = interfaceC5641dMo225w3.mo231d2(0);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            if (zMo231d2) {
                return;
            }
            C5638a.m25523a(connection, "PRAGMA temp_store = MEMORY");
            C5638a.m25523a(connection, "PRAGMA recursive_triggers = 1");
            C5638a.m25523a(connection, "DROP TABLE IF EXISTS room_table_modification_log");
            if (this.useTempTable) {
                C5638a.m25523a(connection, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            } else {
                C5638a.m25523a(connection, C7318x.m30631N("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", BuildConfig.FLAVOR, false, 4, null));
            }
            this.observedTableStates.m49930h();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final InterfaceC3920h<Set<String>> m49950m(@NotNull String[] resolvedTableNames, @NotNull int[] tableIds, boolean emitInitialState) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return C3924j.m20022w(new c(tableIds, emitInitialState, resolvedTableNames, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m49951n(InterfaceC4681b<? super Set<Integer>> interfaceC4681b) throws Throwable {
        d dVar;
        C13656a c13656a;
        Throwable th2;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f47912w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f47912w = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f47910u;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f47912w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C13656a closeBarrier = this.database.getCloseBarrier();
            if (!closeBarrier.m52087a()) {
                return C7223q0.m30231d();
            }
            try {
                if (!this.pendingRefresh.compareAndSet(true, false)) {
                    Set setM30231d = C7223q0.m30231d();
                    closeBarrier.m52089c();
                    return setM30231d;
                }
                if (!this.onAllowRefresh.invoke().booleanValue()) {
                    Set setM30231d2 = C7223q0.m30231d();
                    closeBarrier.m52089c();
                    return setM30231d2;
                }
                AbstractC13084u abstractC13084u = this.database;
                e eVar = new e(null);
                dVar.f47909t = closeBarrier;
                dVar.f47912w = 1;
                Object objM50010W = abstractC13084u.m50010W(false, eVar, dVar);
                if (objM50010W == objM24843e) {
                    return objM24843e;
                }
                c13656a = closeBarrier;
                obj = objM50010W;
            } catch (Throwable th3) {
                c13656a = closeBarrier;
                th2 = th3;
                c13656a.m52089c();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c13656a = (C13656a) dVar.f47909t;
            try {
                C13947o.m52701b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                c13656a.m52089c();
                throw th2;
            }
        }
        Set<Integer> set = (Set) obj;
        if (!set.isEmpty()) {
            this.observedTableVersions.m49936b(set);
            this.onInvalidatedTablesIds.invoke(set);
        }
        c13656a.m52089c();
        return set;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m49952p(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.m49931i(tableIds);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m49953q(@NotNull int[] tableIds) {
        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
        return this.observedTableStates.m49932j(tableIds);
    }

    /* JADX INFO: renamed from: r */
    public final void m49954r(@NotNull Function0<Unit> onRefreshScheduled, @NotNull Function0<Unit> onRefreshCompleted) {
        Intrinsics.checkNotNullParameter(onRefreshScheduled, "onRefreshScheduled");
        Intrinsics.checkNotNullParameter(onRefreshCompleted, "onRefreshCompleted");
        if (this.pendingRefresh.compareAndSet(false, true)) {
            onRefreshScheduled.invoke();
            C0997k.m5804d(this.database.m50020s(), new CoroutineName("Room Invalidation Tracker Refresh"), null, new f(onRefreshCompleted, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m49955s() {
        this.observedTableStates.m49933k();
    }

    /* JADX INFO: renamed from: t */
    public final String[] m49956t(String[] names) {
        Set setM30226b = C7221p0.m30226b();
        for (String str : names) {
            Map<String, Set<String>> map = this.viewTables;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Set<String> set = map.get(lowerCase);
            if (set != null) {
                setM30226b.addAll(set);
            } else {
                setM30226b.add(str);
            }
        }
        return (String[]) C7221p0.m30225a(setM30226b).toArray(new String[0]);
    }

    /* JADX INFO: renamed from: u */
    public final void m49957u(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onAllowRefresh = function0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0074, code lost:
    
        if (p582y4.C13069i0.m49921b(r13, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e0, code lost:
    
        if (p582y4.C13069i0.m49921b(r7, r15, r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e0 -> B:28:0x00e3). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m49958v(InterfaceC13076m interfaceC13076m, int i10, InterfaceC4681b<? super Unit> interfaceC4681b) {
        g gVar;
        InterfaceC13076m interfaceC13076m2;
        int length;
        String[] strArr;
        int i11;
        int i12;
        String str;
        String str2;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i13 = gVar.f47923B;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                gVar.f47923B = i13 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object obj = gVar.f47930z;
        Object objM24843e = C5447c.m24843e();
        int i14 = gVar.f47923B;
        if (i14 != 0) {
            if (i14 == 1) {
                i10 = gVar.f47927w;
                interfaceC13076m = (InterfaceC13076m) gVar.f47924t;
                C13947o.m52701b(obj);
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = gVar.f47929y;
                i12 = gVar.f47928x;
                i11 = gVar.f47927w;
                strArr = (String[]) gVar.f47926v;
                str = (String) gVar.f47925u;
                interfaceC13076m2 = (InterfaceC13076m) gVar.f47924t;
                C13947o.m52701b(obj);
            }
            i12++;
            if (i12 < length) {
                return Unit.f28062a;
            }
            String str3 = strArr[i12];
            if (this.useTempTable) {
                str2 = "TEMP";
            } else {
                str2 = BuildConfig.FLAVOR;
            }
            String str4 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + INSTANCE.m49963b(str, str3) + "` AFTER " + str3 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i11 + " AND invalidated = 0; END";
            gVar.f47924t = interfaceC13076m2;
            gVar.f47925u = str;
            gVar.f47926v = strArr;
            gVar.f47927w = i11;
            gVar.f47928x = i12;
            gVar.f47929y = length;
            gVar.f47923B = 2;
        } else {
            C13947o.m52701b(obj);
            String str5 = "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)";
            gVar.f47924t = interfaceC13076m;
            gVar.f47927w = i10;
            gVar.f47923B = 1;
        }
        String str6 = this.tablesNames[i10];
        String[] strArr2 = f47876m;
        interfaceC13076m2 = interfaceC13076m;
        length = strArr2.length;
        strArr = strArr2;
        i11 = i10;
        i12 = 0;
        str = str6;
        if (i12 < length) {
            return Unit.f28062a;
        }
        String str7 = strArr[i12];
        if (this.useTempTable) {
            str2 = "TEMP";
        } else {
            str2 = BuildConfig.FLAVOR;
        }
        String str8 = "CREATE " + str2 + " TRIGGER IF NOT EXISTS `" + INSTANCE.m49963b(str, str7) + "` AFTER " + str7 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i11 + " AND invalidated = 0; END";
        gVar.f47924t = interfaceC13076m2;
        gVar.f47925u = str;
        gVar.f47926v = strArr;
        gVar.f47927w = i11;
        gVar.f47928x = i12;
        gVar.f47929y = length;
        gVar.f47923B = 2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0085 -> B:20:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: w */
    public final java.lang.Object m49959w(p582y4.InterfaceC13076m r10, int r11, eu.InterfaceC4681b<? super p638kotlin.Unit> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof p582y4.C13075l0.h
            if (r0 == 0) goto L13
            r0 = r12
            y4.l0$h r0 = (p582y4.C13075l0.h) r0
            int r1 = r0.f47931A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f47931A = r1
            goto L18
        L13:
            y4.l0$h r0 = new y4.l0$h
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f47937y
            java.lang.Object r1 = p140fu.C5447c.m24843e()
            int r2 = r0.f47931A
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            int r10 = r0.f47936x
            int r11 = r0.f47935w
            java.lang.Object r2 = r0.f47934v
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.Object r4 = r0.f47933u
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r0.f47932t
            y4.m r5 = (p582y4.InterfaceC13076m) r5
            p634zt.C13947o.m52701b(r12)
            r12 = r4
            goto L87
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            p634zt.C13947o.m52701b(r12)
            java.lang.String[] r12 = r9.tablesNames
            r11 = r12[r11]
            java.lang.String[] r12 = p582y4.C13075l0.f47876m
            int r2 = r12.length
            r4 = 0
            r8 = r11
            r11 = r10
            r10 = r2
            r2 = r12
            r12 = r8
        L52:
            if (r4 >= r10) goto L8b
            r5 = r2[r4]
            y4.l0$a r6 = p582y4.C13075l0.INSTANCE
            java.lang.String r5 = p582y4.C13075l0.Companion.m49962a(r6, r12, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "DROP TRIGGER IF EXISTS `"
            r6.append(r7)
            r6.append(r5)
            r5 = 96
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r0.f47932t = r11
            r0.f47933u = r12
            r0.f47934v = r2
            r0.f47935w = r4
            r0.f47936x = r10
            r0.f47931A = r3
            java.lang.Object r5 = p582y4.C13069i0.m49921b(r11, r5, r0)
            if (r5 != r1) goto L85
            return r1
        L85:
            r5 = r11
            r11 = r4
        L87:
            int r4 = r11 + 1
            r11 = r5
            goto L52
        L8b:
            kotlin.Unit r10 = p638kotlin.Unit.f28062a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p582y4.C13075l0.m49959w(y4.m, int, eu.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: x */
    public final Object m49960x(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        i iVar;
        C13656a c13656a;
        Throwable th2;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i10 = iVar.f47942w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f47942w = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC4681b);
            }
        } else {
            iVar = new i(interfaceC4681b);
        }
        Object obj = iVar.f47940u;
        Object objM24843e = C5447c.m24843e();
        int i11 = iVar.f47942w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C13656a closeBarrier = this.database.getCloseBarrier();
            if (closeBarrier.m52087a()) {
                try {
                    AbstractC13084u abstractC13084u = this.database;
                    j jVar = new j(null);
                    iVar.f47939t = closeBarrier;
                    iVar.f47942w = 1;
                    if (abstractC13084u.m50010W(false, jVar, iVar) == objM24843e) {
                        return objM24843e;
                    }
                    c13656a = closeBarrier;
                    c13656a.m52089c();
                } catch (Throwable th3) {
                    c13656a = closeBarrier;
                    th2 = th3;
                    c13656a.m52089c();
                    throw th2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c13656a = (C13656a) iVar.f47939t;
            try {
                C13947o.m52701b(obj);
                c13656a.m52089c();
            } catch (Throwable th4) {
                th2 = th4;
                c13656a.m52089c();
                throw th2;
            }
        }
        return Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: y */
    public final Pair<String[], int[]> m49961y(@NotNull String[] names) {
        Intrinsics.checkNotNullParameter(names, "names");
        String[] strArrM49956t = m49956t(names);
        int length = strArrM49956t.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArrM49956t[i10];
            Map<String, Integer> map = this.tableIdLookup;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            iArr[i10] = num.intValue();
        }
        return C13951s.m52708a(strArrM49956t, iArr);
    }
}
