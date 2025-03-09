/*==============================================================*/
/* Nom de SGBD :  PostgreSQL 8                                  */
/* Date de création :  09/03/2025 11:59:42                      */
/*==============================================================*/


drop table if exists FRIEND_WITH cascade;

drop table if exists GROUPCHAT cascade;

drop table if exists LIKES cascade;

drop table if exists MEMBER_OF cascade;

drop table if exists MESSAGE cascade;

drop table if exists MLUSER cascade;

drop table if exists PICTURE cascade;

/*==============================================================*/
/* Table : FRIEND_WITH                                          */
/*==============================================================*/
create table FRIEND_WITH (
   UID                  VARCHAR(16)          not null,
   FRIEND_UID           VARCHAR(16)          not null,
   constraint PK_FRIEND_WITH primary key (UID, FRIEND_UID)
);

/*==============================================================*/
/* Table : GROUPCHAT                                            */
/*==============================================================*/
create table GROUPCHAT (
   GID                  SERIAL               not null,
   OWNER_UID            VARCHAR(16)          not null,
   IID                  INT4                 not null,
   GROUP_NAME           VARCHAR(16)          null,
   ISDM                 BOOL                 null,
   constraint PK_GROUPCHAT primary key (GID)
);

/*==============================================================*/
/* Table : LIKES                                                */
/*==============================================================*/
create table LIKES (
   UID                  VARCHAR(16)          not null,
   MID                  INT4                 not null,
   constraint PK_LIKES primary key (UID, MID)
);

/*==============================================================*/
/* Table : MEMBER_OF                                            */
/*==============================================================*/
create table MEMBER_OF (
   UID                  VARCHAR(16)          not null,
   GID                  INT4                 not null,
   constraint PK_MEMBER_OF primary key (UID, GID)
);

/*==============================================================*/
/* Table : MESSAGE                                              */
/*==============================================================*/
create table MESSAGE (
   MID                  SERIAL               not null,
   AUTHOR_UID           VARCHAR(16)          not null,
   SENT_IN_GID          INT4                 not null,
   IID                  INT4                 null,
   CONTENT              TEXT                 null,
   DATE                 TIMESTAMP            null,
   constraint PK_MESSAGE primary key (MID)
);

/*==============================================================*/
/* Table : MLUSER                                               */
/*==============================================================*/
create table MLUSER (
   UID                  VARCHAR(16)          not null,
   IID                  INT4                 not null,
   PSEUDO               VARCHAR(16)          not null,
   EMAIL                VARCHAR(32)          not null,
   PASSWORD             VARCHAR(32)          null,
   constraint PK_MLUSER primary key (UID)
);

/*==============================================================*/
/* Table : PICTURE                                              */
/*==============================================================*/
create table PICTURE (
   IID                  SERIAL               not null,
   IMAGE                BYTEA            null,
   constraint PK_PICTURE primary key (IID)
);

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_FRIEND_MLUSER foreign key (FRIEND_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table FRIEND_WITH
   add constraint FK_FRIEND_W_MLUSER_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_HAS_GROUP_PICTURE foreign key (IID)
      references PICTURE (IID)
      on delete cascade on update cascade;

alter table GROUPCHAT
   add constraint FK_GROUPCHA_OWNER_OF_MLUSER foreign key (OWNER_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table LIKES
   add constraint FK_LIKES_LIKES_MESSAGE foreign key (MID)
      references MESSAGE (MID)
      on delete cascade on update cascade;

alter table LIKES
   add constraint FK_LIKES_LIKES2_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_GROUPCHA foreign key (GID)
      references GROUPCHAT (GID)
      on delete cascade on update cascade;

alter table MEMBER_OF
   add constraint FK_MEMBER_O_MEMBER_OF_MLUSER foreign key (UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table MESSAGE
   add constraint FK_MESSAGE_AUTHOR_OF_MLUSER foreign key (AUTHOR_UID)
      references MLUSER (UID)
      on delete cascade on update cascade;

alter table MESSAGE
   add constraint FK_MESSAGE_MAY_CONTA_PICTURE foreign key (IID)
      references PICTURE (IID)
      on delete cascade on update cascade;

alter table MESSAGE
   add constraint FK_MESSAGE_SENT_IN_GROUPCHA foreign key (SENT_IN_GID)
      references GROUPCHAT (GID)
      on delete cascade on update cascade;

alter table MLUSER
   add constraint FK_MLUSER_HAS_PROFI_PICTURE foreign key (IID)
      references PICTURE (IID)
      on delete cascade on update cascade;

