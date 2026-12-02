package p189i5;

import android.database.sqlite.SQLiteStatement;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p164h5.InterfaceC6103g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i5.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Li5/k;", "Li5/j;", "Lh5/g;", "Landroid/database/sqlite/SQLiteStatement;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteStatement;)V", BuildConfig.FLAVOR, "j", "()V", BuildConfig.FLAVOR, "Z", "()I", "b", "Landroid/database/sqlite/SQLiteStatement;", "sqlite-framework"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6424k extends C6423j implements InterfaceC6103g {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SQLiteStatement delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6424k(@NotNull SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // p164h5.InterfaceC6103g
    /* JADX INFO: renamed from: Z */
    public int mo8102Z() {
        return this.delegate.executeUpdateDelete();
    }

    @Override // p164h5.InterfaceC6103g
    /* JADX INFO: renamed from: j */
    public void mo8107j() {
        this.delegate.execute();
    }
}
