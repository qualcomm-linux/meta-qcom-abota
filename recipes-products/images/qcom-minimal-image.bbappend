#Enable read only rootfs
IMAGE_FEATURES += " read-only-rootfs "

inherit qcom-swupdate-abota-image

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

CORE_IMAGE_EXTRA_INSTALL += "overlayfs-qcom-paths"

CORE_IMAGE_BASE_INSTALL:remove = "var-persist-mount"

CORE_IMAGE_BASE_INSTALL:remove = "qcom-resize-partitions"


CORE_IMAGE_BASE_INSTALL += " \
    qcom-resize-partitions-abota \
    qcom-efiabctl-abota \
    swupdate \
    mirror-copy \
    "

QCOM_PARTITION_FILES_SUBDIR:qcs8300-ride-sx = "partitions/qcs8300-ride-sx/emmc"
QCOM_PARTITION_FILES_SUBDIR:qcm6490-idp = "partitions/qcm6490-idp/emmc"
QCOM_PARTITION_FILES_SUBDIR:iq-8275-evk = "partitions/iq-8275-evk-emmc/emmc"
