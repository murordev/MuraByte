package com.kpgc.timerroot;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/**
 * Installs the Shizuku and KernelSU manager APKs bundled inside MuraByte-pixel
 * and opens their apps. The exploit binary and its kernel profiles are staged
 * separately by the Shizuku user service.
 */
final class BundledInstall {

    static final String SHIZUKU_PKG = "moe.shizuku.privileged.api";
    static final String KERNELSU_PKG = "me.weishu.kernelsu";
    static final String SHIZUKU_ASSET = "shizuku.apk";
    static final String KERNELSU_ASSET = "kernelsu.apk";
    static final String TELEGRAM_URL = "https://t.me/muror_dev";
    static final String DEVELOPER = "@murordev";

    private BundledInstall() {
    }

    static boolean isInstalled(Context ctx, String pkg) {
        try {
            ctx.getPackageManager().getPackageInfo(pkg, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    /**
     * Opens the app when it is already installed; otherwise extracts the
     * bundled APK from assets and hands it to the system package installer.
     */
    static void installOrOpen(Activity activity, String asset, String pkg, String label) {
        if (isInstalled(activity, pkg)) {
            Intent launch = activity.getPackageManager().getLaunchIntentForPackage(pkg);
            if (launch != null) {
                try {
                    activity.startActivity(launch);
                    return;
                } catch (Throwable ignored) {
                }
            }
            Toast.makeText(activity, label + " is installed", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!activity.getPackageManager().canRequestPackageInstalls()) {
            try {
                Intent settings = new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                        Uri.parse("package:" + activity.getPackageName()));
                activity.startActivity(settings);
            } catch (Throwable ignored) {
            }
            Toast.makeText(activity,
                    "Allow installs for MuraByte-pixel, then tap again",
                    Toast.LENGTH_LONG).show();
            return;
        }

        try {
            File dir = new File(activity.getCacheDir(), "apk");
            if (!dir.exists() && !dir.mkdirs()) {
                throw new java.io.IOException("cannot create " + dir);
            }
            File out = new File(dir, asset);
            try (InputStream in = activity.getAssets().open(asset);
                 FileOutputStream os = new FileOutputStream(out)) {
                byte[] buf = new byte[65536];
                int n;
                while ((n = in.read(buf)) > 0) {
                    os.write(buf, 0, n);
                }
            }
            Uri uri = FileProvider.getUriForFile(activity,
                    activity.getPackageName() + ".fileprovider", out);
            Intent install = new Intent(Intent.ACTION_VIEW);
            install.setDataAndType(uri, "application/vnd.android.package-archive");
            install.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                    | Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(install);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(activity, "No package installer found", Toast.LENGTH_LONG).show();
        } catch (Throwable t) {
            Toast.makeText(activity, "Install failed: " + t.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }

    static void openUrl(Activity activity, String url) {
        try {
            activity.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Throwable t) {
            Toast.makeText(activity, "No browser available", Toast.LENGTH_SHORT).show();
        }
    }
}
