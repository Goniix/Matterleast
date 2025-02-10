/*==============================================================*/
/* Nom de SGBD :  PostgreSQL 8                                  */
/* Date de cr�ation :  10/02/2025 15:46:49                      */
/*==============================================================*/


drop index BELONGS_TO2_FK;

drop index BELONGS_TO_FK;

drop index BELONGS_TO_PK;

drop table BELONGS_TO cascade;

drop index FRIENDS2_FK;

drop index FRIENDS_FK;

drop index FRIENDS_PK;

drop table FRIENDS cascade;

drop index ADMIN_FK;

drop index GROUPCHAT_PK;

drop table GROUPCHAT cascade;

drop index SENT_ON_FK;

drop index SENDS_FK;

drop index MESSAGE_PK;

drop table MESSAGE cascade;

drop index USER_PK;

drop table MLUSER;

/*==============================================================*/
/* Table : BELONGS_TO                                           */
/*==============================================================*/
create table BELONGS_TO (
   UID                  VARCHAR(16)          not null,
   GID                  INT4                 not null,
   constraint PK_BELONGS_TO primary key (UID, GID)
);

/*==============================================================*/
/* Index : BELONGS_TO_PK                                        */
/*==============================================================*/
create unique index BELONGS_TO_PK on BELONGS_TO (
UID,
GID
);

/*==============================================================*/
/* Index : BELONGS_TO_FK                                        */
/*==============================================================*/
create  index BELONGS_TO_FK on BELONGS_TO (
UID
);

/*==============================================================*/
/* Index : BELONGS_TO2_FK                                       */
/*==============================================================*/
create  index BELONGS_TO2_FK on BELONGS_TO (
GID
);

/*==============================================================*/
/* Table : FRIENDS                                              */
/*==============================================================*/
create table FRIENDS (
   MLU_UID              VARCHAR(16)          not null,
   UID                  VARCHAR(16)          not null,
   constraint PK_FRIENDS primary key (MLU_UID, UID)
);

/*==============================================================*/
/* Index : FRIENDS_PK                                           */
/*==============================================================*/
create unique index FRIENDS_PK on FRIENDS (
MLU_UID,
UID
);

/*==============================================================*/
/* Index : FRIENDS_FK                                           */
/*==============================================================*/
create  index FRIENDS_FK on FRIENDS (
MLU_UID
);

/*==============================================================*/
/* Index : FRIENDS2_FK                                          */
/*==============================================================*/
create  index FRIENDS2_FK on FRIENDS (
UID
);

/*==============================================================*/
/* Table : GROUPCHAT                                            */
/*==============================================================*/
create table GROUPCHAT (
   GID                  SERIAL               not null,
   UID                  VARCHAR(16)          not null,
   NAME                 VARCHAR(16)          null,
   constraint PK_GROUPCHAT primary key (GID)
);

/*==============================================================*/
/* Index : GROUPCHAT_PK                                         */
/*==============================================================*/
create unique index GROUPCHAT_PK on GROUPCHAT (
GID
);

/*==============================================================*/
/* Index : ADMIN_FK                                             */
/*==============================================================*/
create  index ADMIN_FK on GROUPCHAT (
UID
);

/*==============================================================*/
/* Table : MESSAGE                                              */
/*==============================================================*/
create table MESSAGE (
   CONTENT              TEXT                 null,
   MID                  SERIAL               not null,
   UID                  VARCHAR(16)          not null,
   GID                  INT4                 not null,
   DATE                 DATE                 null,
   constraint PK_MESSAGE primary key (MID)
);

/*==============================================================*/
/* Index : MESSAGE_PK                                           */
/*==============================================================*/
create unique index MESSAGE_PK on MESSAGE (
MID
);

/*==============================================================*/
/* Index : SENDS_FK                                             */
/*==============================================================*/
create  index SENDS_FK on MESSAGE (
UID
);

/*==============================================================*/
/* Index : SENT_ON_FK                                           */
/*==============================================================*/
create  index SENT_ON_FK on MESSAGE (
GID
);

/*==============================================================*/
/* Table : MLUSER                                               */
/*==============================================================*/
create table MLUSER (
   UID                  VARCHAR(16)          not null,
   PSEUDO               VARCHAR(16)          not null,
   EMAIL                VARCHAR(32)          not null,
   PASSWORD             VARCHAR(32)          null,
   constraint PK_MLUSER primary key (UID)
);

/*==============================================================*/
/* Index : USER_PK                                              */
/*==============================================================*/
create unique index USER_PK on MLUSER (
UID
);

alter table BELONGS_TO
   add constraint FK_BELONGS__BELONGS_T_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table BELONGS_TO
   add constraint FK_BELONGS__BELONGS_T_GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete restrict on update restrict;

alter table FRIENDS
   add constraint FK_FRIENDS_FRIENDS_MLUSER foreign key (MLU_UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table FRIENDS
   add constraint FK_FRIENDS_FRIENDS2_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_ADMIN_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table MESSAGE
   add constraint FK_MESSAGE_SENDS_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete restrict on update restrict;

alter table MESSAGE
   add constraint FK_MESSAGE_SENT_ON_GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete restrict on update restrict;

