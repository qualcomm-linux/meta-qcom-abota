SUMMARY = "Qualcomm UEFI secure on-device daemon (uefi_sec) - MinkCom variant"
DESCRIPTION = "uefi_mink_sec: on-device systemd daemon that periodically syncs the UEFI \
secure-variable tables to the UEFISecApp trustlet. This recipe builds the \
MinkCom-based 'uefi_sec_mink' variant from cbsp-boot-utilities"
HOMEPAGE = "https://github.com/qualcomm/cbsp-boot-utilities"

LICENSE = "BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=7a434440b651f4a472ca93716d01033a"

# uefi_sec_mink was added by PR #67 "uefi_sec_mink: add MinkCom-based UEFI
# security utility", merged into qualcomm/cbsp-boot-utilities main.

SRC_URI = "git://github.com/qualcomm/cbsp-boot-utilities.git;protocol=https;branch=main"
SRCREV = "af698c66700df566e1617f82014e10ae6b0b66e4"

S = "${UNPACKDIR}/${BP}/uefi_sec_mink"

inherit autotools pkgconfig systemd

# glib-2.0                 - required by configure.ac (PKG_CHECK_MODULES GLIB)
# minkipc                  - provides minkadaptor.pc, <MinkCom.h> and -lminkadaptor
# mink-idl-compiler-native - provides the host 'idlc' used to generate the
#                            IClientEnv/IIO/ICredentials/IUEFISecApp headers
DEPENDS += " \
    glib-2.0 \
    minkipc \
    mink-idl-compiler-native \
"

# Resolve the systemd unit dir explicitly instead of letting configure probe
# pkg-config (which can return a host path under cross-compilation).
EXTRA_OECONF += "--with-systemdunitdir=${systemd_system_unitdir}"

SYSTEMD_SERVICE:${PN} = "uefi_sec_mink.service"

# uefi_sec_mink.service: Requires=qteesupplicant.service, provided by minkipc.
RDEPENDS:${PN} += "minkipc-qteesupplicant"
