package p630zp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p158h.AbstractC6062a;
import p467u2.C11580c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zp.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lzp/d;", "Lh/a;", "Lzp/c;", "Lzp/i;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lzp/c;)Landroid/content/Intent;", BuildConfig.FLAVOR, "resultCode", "intent", "b", "(ILandroid/content/Intent;)Lzp/i;", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13889d extends AbstractC6062a<JpMyNumberNfcReaderConfig, AbstractC13894i> {
    @Override // p158h.AbstractC6062a
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(@NotNull Context context, @NotNull JpMyNumberNfcReaderConfig input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent(context, C13902q.f50467a.m52580a());
        intent.putExtra("EXTRA_JP_MY_NUMBER_NFC_READER_CONFIG", input);
        return intent;
    }

    @Override // p158h.AbstractC6062a
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC13894i parseResult(int resultCode, @Nullable Intent intent) {
        Bundle extras;
        AbstractC13894i abstractC13894i;
        return (intent == null || (extras = intent.getExtras()) == null || (abstractC13894i = (AbstractC13894i) C11580c.m44976a(extras, "EXTRA_JP_MY_NUMBER_NFC_RESULT", AbstractC13894i.class)) == null) ? AbstractC13894i.a.f50419a : abstractC13894i;
    }
}
