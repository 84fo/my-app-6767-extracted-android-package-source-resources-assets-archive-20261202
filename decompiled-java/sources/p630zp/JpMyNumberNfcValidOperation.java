package p630zp;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zp.r, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001\u0015B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006!"}, m29992d2 = {"Lzp/r;", BuildConfig.FLAVOR, "Lzp/b;", "operation", BuildConfig.FLAVOR, "nonce", "Lzp/a;", "hashAlgorithm", BuildConfig.FLAVOR, "passwords", "<init>", "(Lzp/b;Ljava/lang/String;Lzp/a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lzp/b;", "c", "()Lzp/b;", "b", "Ljava/lang/String;", "Lzp/a;", "()Lzp/a;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class JpMyNumberNfcValidOperation {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13887b operation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13886a hashAlgorithm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> passwords;

    /* JADX INFO: renamed from: zp.r$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lzp/r$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$Attributes;", "attributes", "Lzp/r;", "a", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/JpMyNumberNfcScan$Attributes;)Lzp/r;", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final JpMyNumberNfcValidOperation m52587a(@Nullable JpMyNumberNfcScan.Attributes attributes) {
            EnumC13887b enumC13887bM52511a;
            String nonce;
            EnumC13886a enumC13886aM52506a;
            List<String> passwords;
            if (attributes == null || (enumC13887bM52511a = EnumC13887b.INSTANCE.m52511a(attributes.getOperation())) == null || (nonce = attributes.getNonce()) == null || (enumC13886aM52506a = EnumC13886a.INSTANCE.m52506a(attributes.getHashAlgorithm())) == null || (passwords = attributes.getPasswords()) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : passwords) {
                if (str == null || str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() < enumC13887bM52511a.getRequiredPasswordCount()) {
                return null;
            }
            return new JpMyNumberNfcValidOperation(enumC13887bM52511a, nonce, enumC13886aM52506a, arrayList);
        }

        public Companion() {
        }
    }

    public JpMyNumberNfcValidOperation(@NotNull EnumC13887b operation, @NotNull String nonce, @NotNull EnumC13886a hashAlgorithm, @NotNull List<String> passwords) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(hashAlgorithm, "hashAlgorithm");
        Intrinsics.checkNotNullParameter(passwords, "passwords");
        this.operation = operation;
        this.nonce = nonce;
        this.hashAlgorithm = hashAlgorithm;
        this.passwords = passwords;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC13886a getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC13887b getOperation() {
        return this.operation;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<String> m52586d() {
        return this.passwords;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JpMyNumberNfcValidOperation)) {
            return false;
        }
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperation = (JpMyNumberNfcValidOperation) other;
        return this.operation == jpMyNumberNfcValidOperation.operation && Intrinsics.m30301c(this.nonce, jpMyNumberNfcValidOperation.nonce) && this.hashAlgorithm == jpMyNumberNfcValidOperation.hashAlgorithm && Intrinsics.m30301c(this.passwords, jpMyNumberNfcValidOperation.passwords);
    }

    public int hashCode() {
        return (((((this.operation.hashCode() * 31) + this.nonce.hashCode()) * 31) + this.hashAlgorithm.hashCode()) * 31) + this.passwords.hashCode();
    }

    @NotNull
    public String toString() {
        return "JpMyNumberNfcValidOperation(operation=" + this.operation + ", hashAlgorithm=" + this.hashAlgorithm + ", nonce=<redacted>, passwords=<redacted>)";
    }
}
