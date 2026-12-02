package pn;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.InterfaceC4072i;
import p313nn.C8804m;
import p342on.C9745f;
import p605yu.C13422p;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7225r0;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: pn.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\b\u0001\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\f2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0002¢\u0006\u0004\b!\u0010\u000eR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006("}, m29992d2 = {"Lpn/e;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lpn/g;", "viewStates", "<init>", "(Ljava/util/Map;)V", "()V", BuildConfig.FLAVOR, "Lnn/m;", "retaining", BuildConfig.FLAVOR, "d", "(Ljava/util/Collection;)V", "retainedRenderings", "Landroid/view/View;", "oldViewMaybe", "newView", "h", "(Ljava/util/Collection;Landroid/view/View;Landroid/view/View;)V", "key", "Le5/i;", "parentOwner", "a", "(Ljava/lang/String;Le5/i;)V", "b", "Lpn/e$a;", "from", "f", "(Lpn/e$a;)V", "g", "()Lpn/e$a;", "e", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "Lon/f;", "Lon/f;", "stateRegistryAggregator", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C10087e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ViewStateFrame> viewStates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C9745f stateRegistryAggregator;

    /* JADX INFO: renamed from: pn.e$b */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lnn/m;", "it", BuildConfig.FLAVOR, "a", "(Lnn/m;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class b extends AbstractC7267m implements Function1<C8804m<?>, String> {

        /* JADX INFO: renamed from: i */
        public static final b f37882i = new b();

        public b() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(@NotNull C8804m<?> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCompatibilityKey();
        }
    }

    public C10087e(@NotNull Map<String, ViewStateFrame> viewStates) {
        Intrinsics.checkNotNullParameter(viewStates, "viewStates");
        this.viewStates = viewStates;
        this.stateRegistryAggregator = new C9745f();
    }

    /* JADX INFO: renamed from: a */
    public final void m40239a(@NotNull String key, @NotNull InterfaceC4072i parentOwner) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        this.stateRegistryAggregator.m39055f(key, parentOwner);
    }

    /* JADX INFO: renamed from: b */
    public final void m40240b() {
        this.stateRegistryAggregator.m39056g();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, ViewStateFrame> m40241c() {
        return this.viewStates;
    }

    /* JADX INFO: renamed from: d */
    public final void m40242d(@NotNull Collection<? extends C8804m<?>> retaining) {
        Intrinsics.checkNotNullParameter(retaining, "retaining");
        Collection<? extends C8804m<?>> collection = retaining;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((C8804m) it.next()).getCompatibilityKey());
        }
        m40243e(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final void m40243e(Collection<String> retaining) {
        C7229u.m30247E(this.viewStates.keySet(), C7225r0.m30235h(this.viewStates.keySet(), retaining));
        this.stateRegistryAggregator.m39059j(retaining);
    }

    /* JADX INFO: renamed from: f */
    public final void m40244f(@NotNull a from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.viewStates.clear();
        this.viewStates.putAll(from.m40247a());
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final a m40245g() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m40246h(@NotNull Collection<? extends C8804m<?>> retainedRenderings, @Nullable View oldViewMaybe, @NotNull View newView) {
        Intrinsics.checkNotNullParameter(retainedRenderings, "retainedRenderings");
        Intrinsics.checkNotNullParameter(newView, "newView");
        String strM40252b = C10088f.m40252b(newView);
        Set setM51117A = C13422p.m51117A(C13422p.m51130x(CollectionsKt.m30023U(retainedRenderings), b.f37882i));
        if (retainedRenderings.size() != setM51117A.size()) {
            throw new IllegalArgumentException(("Duplicate entries not allowed in " + retainedRenderings + '.').toString());
        }
        this.stateRegistryAggregator.m39057h(newView, strM40252b);
        ViewStateFrame viewStateFrameRemove = this.viewStates.remove(strM40252b);
        if (viewStateFrameRemove != null) {
            newView.restoreHierarchyState(viewStateFrameRemove.m40253a());
        }
        if (oldViewMaybe != null) {
            String strM40252b2 = C10088f.m40252b(oldViewMaybe);
            if (!setM51117A.contains(strM40252b2)) {
                strM40252b2 = null;
            }
            if (strM40252b2 != null) {
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                oldViewMaybe.saveHierarchyState(sparseArray);
                Map<String, ViewStateFrame> mapM40241c = m40241c();
                Pair pairM52708a = C13951s.m52708a(strM40252b2, new ViewStateFrame(strM40252b2, sparseArray));
                mapM40241c.put(pairM52708a.m30000c(), pairM52708a.m30001d());
                this.stateRegistryAggregator.m39062m(strM40252b2);
            }
        }
        m40243e(C7225r0.m30237j(setM51117A, strM40252b));
    }

    /* JADX INFO: renamed from: pn.e$a */
    @Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0019"}, m29992d2 = {"Lpn/e$a;", "Landroid/os/Parcelable;", "Lpn/e;", "viewStateCache", "<init>", "(Lpn/e;)V", "Landroid/os/Parcel;", Payload.SOURCE, "(Landroid/os/Parcel;)V", BuildConfig.FLAVOR, "describeContents", "()I", "out", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lpn/g;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "viewStates", "CREATOR", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a implements Parcelable {

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, ViewStateFrame> viewStates;

        /* JADX INFO: renamed from: pn.e$a$a, reason: collision with other inner class name and from kotlin metadata */
        @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lpn/e$a$a;", "Landroid/os/Parcelable$Creator;", "Lpn/e$a;", "<init>", "()V", "Landroid/os/Parcel;", Payload.SOURCE, "a", "(Landroid/os/Parcel;)Lpn/e$a;", BuildConfig.FLAVOR, "size", BuildConfig.FLAVOR, "b", "(I)[Lpn/e$a;", "wf1-container-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
        public static final class Companion implements Parcelable.Creator<a> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(@NotNull Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new a(source);
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int size) {
                return new a[size];
            }

            public Companion() {
            }
        }

        public a(@NotNull C10087e viewStateCache) {
            Intrinsics.checkNotNullParameter(viewStateCache, "viewStateCache");
            this.viewStates = C7211k0.m30130w(viewStateCache.m40241c());
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, ViewStateFrame> m40247a() {
            return this.viewStates;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeMap(this.viewStates);
        }

        public a(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            source.readMap(C7260h0.m30363d(linkedHashMap), C10087e.class.getClassLoader());
            this.viewStates = C7211k0.m30130w(linkedHashMap);
        }
    }

    public C10087e() {
        this(new LinkedHashMap());
    }
}
