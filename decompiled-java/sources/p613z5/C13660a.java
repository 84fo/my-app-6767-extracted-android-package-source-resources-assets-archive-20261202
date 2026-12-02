package p613z5;

import android.content.ContentValues;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p025b5.InterfaceC1114a;
import p164h5.InterfaceC6099c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z5.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lz5/a;", "Lb5/a;", "<init>", "()V", "Lh5/c;", "db", BuildConfig.FLAVOR, "a", "(Lh5/c;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13660a implements InterfaceC1114a {
    @Override // p025b5.InterfaceC1114a
    /* JADX INFO: renamed from: a */
    public void mo6305a(@NotNull InterfaceC6099c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo8080V("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        db2.mo8088u2("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}
