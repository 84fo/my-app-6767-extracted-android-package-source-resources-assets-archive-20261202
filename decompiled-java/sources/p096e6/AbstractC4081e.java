package p096e6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e6.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Le6/e;", "T", "Le6/h;", "Landroid/content/Context;", "context", "Li6/b;", "taskExecutor", "<init>", "(Landroid/content/Context;Li6/b;)V", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "l", "(Landroid/content/Intent;)V", "i", "()V", "j", "Landroid/content/BroadcastReceiver;", "f", "Landroid/content/BroadcastReceiver;", "broadcastReceiver", "Landroid/content/IntentFilter;", "k", "()Landroid/content/IntentFilter;", "intentFilter", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC4081e<T> extends AbstractC4084h<T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final BroadcastReceiver broadcastReceiver;

    /* JADX INFO: renamed from: e6.e$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"e6/e$a", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC4081e<T> f17053a;

        public a(AbstractC4081e<T> abstractC4081e) {
            this.f17053a = abstractC4081e;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.f17053a.mo20422l(intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4081e(@NotNull Context context, @NotNull InterfaceC6426b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.broadcastReceiver = new a(this);
    }

    @Override // p096e6.AbstractC4084h
    /* JADX INFO: renamed from: i */
    public void mo20428i() {
        AbstractC13134w.m50183e().mo50186a(C4082f.f17054a, getClass().getSimpleName() + ": registering receiver");
        getAppContext().registerReceiver(this.broadcastReceiver, mo20421k());
    }

    @Override // p096e6.AbstractC4084h
    /* JADX INFO: renamed from: j */
    public void mo20429j() {
        AbstractC13134w.m50183e().mo50186a(C4082f.f17054a, getClass().getSimpleName() + ": unregistering receiver");
        getAppContext().unregisterReceiver(this.broadcastReceiver);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public abstract IntentFilter mo20421k();

    /* JADX INFO: renamed from: l */
    public abstract void mo20422l(@NotNull Intent intent);
}
