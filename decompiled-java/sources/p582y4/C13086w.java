package p582y4;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p025b5.AbstractC1115b;
import p025b5.InterfaceC1114a;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y4.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0005\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "migrationStartAndEndVersions", "migrationsNotRequiredFrom", BuildConfig.FLAVOR, "b", "(Ljava/util/Set;Ljava/util/Set;)V", "Ly4/u;", "Ly4/c;", "configuration", "a", "(Ly4/u;Ly4/c;)V", "c", "room-runtime"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "androidx/room/RoomDatabaseKt")
public final /* synthetic */ class C13086w {
    /* JADX INFO: renamed from: a */
    public static final void m50055a(@NotNull AbstractC13084u abstractC13084u, @NotNull C13056c configuration) {
        Intrinsics.checkNotNullParameter(abstractC13084u, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<InterfaceC12969c<? extends InterfaceC1114a>> setMo5094w = abstractC13084u.mo5094w();
        int size = configuration.autoMigrationSpecs.size();
        boolean[] zArr = new boolean[size];
        Iterator<InterfaceC12969c<? extends InterfaceC1114a>> it = setMo5094w.iterator();
        while (true) {
            int i10 = -1;
            if (!it.hasNext()) {
                int size2 = configuration.autoMigrationSpecs.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                for (AbstractC1115b abstractC1115b : abstractC13084u.mo5090j(linkedHashMap)) {
                    if (!configuration.migrationContainer.m50042c(abstractC1115b.startVersion, abstractC1115b.endVersion)) {
                        configuration.migrationContainer.m50040a(abstractC1115b);
                    }
                }
                return;
            }
            InterfaceC12969c<? extends InterfaceC1114a> next = it.next();
            int size3 = configuration.autoMigrationSpecs.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i12 = size3 - 1;
                    if (next.mo30346b(configuration.autoMigrationSpecs.get(size3))) {
                        zArr[size3] = true;
                        i10 = size3;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        size3 = i12;
                    }
                }
            }
            if (i10 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + next.mo30347f() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, configuration.autoMigrationSpecs.get(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m50056b(@NotNull Set<Integer> migrationStartAndEndVersions, @NotNull Set<Integer> migrationsNotRequiredFrom) {
        Intrinsics.checkNotNullParameter(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        Intrinsics.checkNotNullParameter(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator<Integer> it = migrationStartAndEndVersions.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m50057c(@NotNull AbstractC13084u abstractC13084u, @NotNull C13056c configuration) {
        Intrinsics.checkNotNullParameter(abstractC13084u, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Map<InterfaceC12969c<?>, List<InterfaceC12969c<?>>> mapM50025z = abstractC13084u.m50025z();
        boolean[] zArr = new boolean[configuration.typeConverters.size()];
        for (Map.Entry<InterfaceC12969c<?>, List<InterfaceC12969c<?>>> entry : mapM50025z.entrySet()) {
            InterfaceC12969c<?> key = entry.getKey();
            for (InterfaceC12969c<?> interfaceC12969c : entry.getValue()) {
                int size = configuration.typeConverters.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i10 = size - 1;
                    if (interfaceC12969c.mo30346b(configuration.typeConverters.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i10 < 0) {
                            size = -1;
                            break;
                        }
                        size = i10;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + interfaceC12969c.mo30347f() + ") for " + key.mo30347f() + " is missing in the database configuration.").toString());
                }
                abstractC13084u.m50011f(interfaceC12969c, configuration.typeConverters.get(size));
            }
        }
        int size2 = configuration.typeConverters.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.typeConverters.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }
}
