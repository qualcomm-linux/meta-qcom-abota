FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append:qcom-distro = " \
    file://0001-selinux-Introduced-the-initial-SELinux-policy-for-SW.patch \
    file://0002-Selinux-added-sepolicy-to-resolve-scp-lcs-net-and-ov.patch \
"
